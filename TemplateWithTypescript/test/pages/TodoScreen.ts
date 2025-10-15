class TodoScreen {

    get addTodoButton() {
        return $('android=new UiSelector().resourceId("com.vrproductiveapps.whendo:id/fab")');
    }

    // Componentes para determinar la alarma creada
    get titleTodoTextBox() {
        return $('android=new UiSelector().resourceId("com.vrproductiveapps.whendo:id/noteTextTitle")');
    }

    get noteTodoTextBox() {
        return $('android=new UiSelector().resourceId("com.vrproductiveapps.whendo:id/noteTextNotes")');
    }

    get saveTodoButton() {
        return $('~Save');
    }

    // Componente para validar el test
    get listTodo() {
        return $('android=new UiSelector().resourceId("com.vrproductiveapps.whendo:id/home_list_item_text")');
    }

    // funciones
    async AddTodo(title: string, note: string) {
        await this.addTodoButton.click();
        await this.titleTodoTextBox.setValue(title);
        await this.noteTodoTextBox.setValue(note);
        await this.saveTodoButton.click();
    }

    async getListTodo() {
        return await this.listTodo.getText();
    }
}

export default new TodoScreen();