/** Central place for every validation rule of the application. */

function normalizeSpaces(text: string): string {
    return (text || "").trim().replace(/\s+/g, " ");
}

function fullMatch(pattern: string, text: string): boolean {
    return new RegExp("^(?:" + pattern + ")$", "u").test(text);
}

// ------------------------------------------------------------------ login
function isValidUserName(text: string): boolean {
    return fullMatch("[A-Za-z0-9_]{3,20}", text);
}

function isValidPassword(text: string): boolean {
    return fullMatch("\\S{4,20}", text);
}

// ---------------------------------------------------------------- contact
function isValidId(text: string): boolean {
    return fullMatch("[0-9]{1,9}", text) && Number(text) > 0;
}

function isValidFullName(text: string): boolean {
    return fullMatch("\\p{L}{2,}( \\p{L}{2,})+", normalizeSpaces(text));
}

function isValidEmail(text: string): boolean {
    return fullMatch("[A-Za-z0-9_%+-]+(\\.[A-Za-z0-9_%+-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}", text);
}

function isValidCellPhone(text: string): boolean {
    return fullMatch("09[0-9]{8}", text);
}

/** Optional field. */
function isValidInstagram(text: string): boolean {
    return text === "" || fullMatch("[A-Za-z0-9._]{1,30}", text);
}

/** Optional field. */
function isValidFacebook(text: string): boolean {
    return text === "" || fullMatch("[A-Za-z0-9.]{5,50}", text);
}

function isValidBirthDate(text: string): boolean {
    const date = parseDate(text);
    if (date === null) {
        return false;
    }
    const today = startOfToday();
    const oldest = new Date(today.getFullYear() - 120, today.getMonth(), today.getDate());
    return date.getTime() <= today.getTime() && date.getTime() >= oldest.getTime();
}

function isValidComments(text: string): boolean {
    return text.length <= MAX_COMMENTS;
}

// ----------------------------------------------------------------- search
function isValidSearchText(text: string): boolean {
    return fullMatch("[\\p{L}0-9 ._@%+\\-]{0,60}", text);
}
