package com.todo.tests;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import org.testng.annotations.Test;
import com.todos.pages.TodoPage;
import com.todos.utils.Setup;

public class AddTodoTest extends Setup {

	public AddTodoTest() throws IOException {
		super();
	}

	TodoPage todoPage;

	@Test(priority = 1)
	public void iCanAddTodo() throws IOException {
		todoPage = new TodoPage();
		
		Boolean todoField = todoPage.isElementDisplayed(todoPage.inputText);
		System.out.println(todoField);
		assertTrue(todoField);
		todoPage.submitTodo(prop.getProperty("todo1"));
		System.out.println(todoField);

		String elementTodo = todoPage.checkElementContains(todoPage.todoText);
		System.out.println("Expected: " + prop.getProperty("todo1"));
		System.out.println("Actual: " + elementTodo);
		assertTrue(elementTodo.contains(prop.getProperty("todo1")));
		
		Boolean checkBox =todoPage.isCheckboxSelected(TodoPage.checkbox);
		assertFalse(checkBox);
		
		
	}

}
