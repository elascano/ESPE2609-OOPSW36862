// @author Carlos Parra, ByteWorks, @ESPE
import * as readline from "node:readline";
import * as path from "node:path";
import { fileURLToPath } from "node:url";
import { Vehicle } from "../model/Vehicle.ts";
import { JsonFileManager } from "../controller/JsonFileManager.ts";
import { VehicleController } from "../controller/VehicleController.ts";

const FILE = path.resolve(path.dirname(fileURLToPath(import.meta.url)), "../../data/vehicles.json");

type Prompt = (label: string) => Promise<string>;

function makePrompt(rl: readline.Interface): Prompt {
  const lines = rl[Symbol.asyncIterator]();
  return async (label: string) => {
    process.stdout.write(label);
    const { value, done } = await lines.next();
    if (done) {
      console.log();
      process.exit(0);
    }
    if (!process.stdin.isTTY) console.log(value);
    return value as string;
  };
}

async function readInt(ask: Prompt, label: string, min: number): Promise<number> {
  while (true) {
    const value = Number((await ask(label)).trim());
    if (Number.isInteger(value) && value >= min) return value;
    console.log(`  Invalid value. Enter an integer >= ${min}.`);
  }
}

async function readText(ask: Prompt, label: string): Promise<string> {
  while (true) {
    const text = (await ask(label)).trim();
    if (text !== "") return text;
    console.log("  This field cannot be empty.");
  }
}

function printList(title: string, vehicles: Vehicle[]): void {
  console.log(`\n=== ${title} (${vehicles.length}) ===`);
  if (vehicles.length === 0) console.log("  (no vehicles)");
  vehicles.forEach((vehicle, index) => console.log(`${index + 1}. ${vehicle.toString()}`));
}

async function main(): Promise<void> {
  const rl = readline.createInterface({ input: process.stdin, terminal: false });
  const ask = makePrompt(rl);
  const fileManager = new JsonFileManager(FILE);
  const controller = new VehicleController();
  controller.setAll(fileManager.load());
  console.log("Hello this is Carlos's Vehicle App - Exam solution");
  console.log("===========================================================");

  while (true) {
    console.log("\n--- VEHICLE MENU ---");
    console.log("1. Add vehicle");
    console.log("2. Show vehicles");
    console.log("3. Search vehicle by ID");
    console.log("4. Update vehicle");
    console.log("5. Delete vehicle");
    console.log("6. Save to JSON file");
    console.log("7. Read from JSON file");
    console.log("0. Exit");
    const option = (await ask("Option: ")).trim();

    if (option === "1") {
      const id = await readInt(ask, "ID (integer): ", 1);
      const vehicle = new Vehicle(id, await readText(ask, "Brand: "), await readText(ask, "Model: "), await readInt(ask, "Year: ", 1886));
      console.log(controller.add(vehicle) ? "  Vehicle added to the array." : "  That ID already exists.");
    } else if (option === "2") {
      printList("Vehicles in memory", controller.getAll());
    } else if (option === "3") {
      const vehicle = controller.findById(await readInt(ask, "ID: ", 1));
      console.log(vehicle ? `  ${vehicle.toString()}` : "  Vehicle not found.");
    } else if (option === "4") {
      const id = await readInt(ask, "ID of the vehicle to update: ", 1);
      if (controller.findById(id) === undefined) {
        console.log("  Vehicle not found.");
      } else {
        controller.update(id, await readText(ask, "New brand: "), await readText(ask, "New model: "), await readInt(ask, "New year: ", 1886));
        console.log("  Vehicle updated.");
      }
    } else if (option === "5") {
      console.log(controller.delete(await readInt(ask, "ID: ", 1)) ? "  Vehicle deleted." : "  Vehicle not found.");
    } else if (option === "6") {
      fileManager.save(controller.getAll());
      console.log(`  ${controller.getAll().length} vehicle(s) saved to data/vehicles.json`);
    } else if (option === "7") {
      printList("Vehicles read from JSON file", fileManager.load());
    } else if (option === "0") {
      console.log("Bye!");
      break;
    } else {
      console.log("  Invalid option.");
    }
  }
  rl.close();
}

main();
