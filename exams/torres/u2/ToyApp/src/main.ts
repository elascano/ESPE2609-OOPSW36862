import { ToyRepository } from './models/ToyRepository';
import { ToyController } from './controllers/ToyController';
import { ToyView } from './views/ToyView';

const repository = new ToyRepository();
const controller = new ToyController(repository);
const view = new ToyView();

try {
    const toy1 = controller.createToy('T01', 'Action Figure', 20.00);
    view.displayMessage('Created Toy:');
    view.displayToy(toy1);

    controller.createToy('T02', 'Board Game', 35.00);
    controller.createToy('T03', 'Building Blocks', 50.00);

    view.displayMessage('\nAll Toys:');
    view.displayToyList(controller.getAllToys());

    view.displayMessage('\nFind Toy T02:');
    view.displayToy(controller.getToyById('T02'));

    controller.deleteToy('T01');
    view.displayMessage('\nToy T01 deleted successfully.');
} catch (error) {
    view.displayError(error);
}