/** SHA-256 (synchronous, so it also works when the page is opened from a file). */
function sha256Hex(message: string): string {
    const bytes = new TextEncoder().encode(message);
    const primes: number[] = [];
    for (let n = 2; primes.length < 64; n++) {
        if (primes.every((p) => n % p !== 0)) {
            primes.push(n);
        }
    }
    const frac = (x: number): number => Math.floor((x - Math.floor(x)) * 4294967296);
    const K = primes.map((p) => frac(Math.cbrt(p)));
    const H = primes.slice(0, 8).map((p) => frac(Math.sqrt(p)));

    const bitLength = bytes.length * 8;
    const paddedLength = (((bytes.length + 8) >> 6) + 1) << 6;
    const data = new Uint8Array(paddedLength);
    data.set(bytes);
    data[bytes.length] = 0x80;
    const view = new DataView(data.buffer);
    view.setUint32(paddedLength - 8, Math.floor(bitLength / 4294967296));
    view.setUint32(paddedLength - 4, bitLength >>> 0);

    const rotr = (x: number, n: number): number => (x >>> n) | (x << (32 - n));
    const w = new Array<number>(64);
    for (let offset = 0; offset < paddedLength; offset += 64) {
        for (let i = 0; i < 16; i++) {
            w[i] = view.getUint32(offset + i * 4);
        }
        for (let i = 16; i < 64; i++) {
            const s0 = rotr(w[i - 15], 7) ^ rotr(w[i - 15], 18) ^ (w[i - 15] >>> 3);
            const s1 = rotr(w[i - 2], 17) ^ rotr(w[i - 2], 19) ^ (w[i - 2] >>> 10);
            w[i] = (w[i - 16] + s0 + w[i - 7] + s1) >>> 0;
        }
        let [a, b, c, d, e, f, g, h] = H;
        for (let i = 0; i < 64; i++) {
            const S1 = rotr(e, 6) ^ rotr(e, 11) ^ rotr(e, 25);
            const ch = (e & f) ^ (~e & g);
            const t1 = (h + S1 + ch + K[i] + w[i]) >>> 0;
            const S0 = rotr(a, 2) ^ rotr(a, 13) ^ rotr(a, 22);
            const maj = (a & b) ^ (a & c) ^ (b & c);
            const t2 = (S0 + maj) >>> 0;
            h = g; g = f; f = e; e = (d + t1) >>> 0;
            d = c; c = b; b = a; a = (t1 + t2) >>> 0;
        }
        const v = [a, b, c, d, e, f, g, h];
        for (let i = 0; i < 8; i++) {
            H[i] = (H[i] + v[i]) >>> 0;
        }
    }
    return H.map((x) => x.toString(16).padStart(8, "0")).join("");
}
