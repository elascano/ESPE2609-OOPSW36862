// @author Carlos Parra, ByteWorks, @ESPE
import * as fs from "node:fs";
import * as path from "node:path";
import { Vehicle, type VehicleData } from "../model/Vehicle.ts";

export class JsonFileManager {
  private filePath: string;

  constructor(filePath: string) {
    this.filePath = filePath;
  }

  save(vehicles: Vehicle[]): void {
    fs.mkdirSync(path.dirname(this.filePath), { recursive: true });
    fs.writeFileSync(this.filePath, JSON.stringify(vehicles, null, 2), "utf-8");
  }

  load(): Vehicle[] {
    if (!fs.existsSync(this.filePath)) return [];
    try {
      const text = fs.readFileSync(this.filePath, "utf-8").trim();
      if (text === "") return [];
      return (JSON.parse(text) as VehicleData[]).map((data) => Vehicle.fromJSON(data));
    } catch (error) {
      console.log(`Error reading the file --> ${(error as Error).message}`);
      return [];
    }
  }
}
