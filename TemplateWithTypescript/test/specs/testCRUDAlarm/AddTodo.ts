import AlarmScreen from "../../pages/TodoScreen";


describe('Beneficiario Mismo Banco - Creación y validación de datos', () => {
  beforeEach(async () => {
    // await beforeLogin();  Crear función para el login y ejecutarlo aqui antes de cada test
  });

  afterEach(async () => {
    
  });

  it('Verificar que se puede crear un todo', async () => {
    await AlarmScreen.AddTodo('Hola', 'Hola');
    const list = await AlarmScreen.getListTodo();
    expect(list).toContain('Hola');
  });
});