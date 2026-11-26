package org.example.beanscopes;

import org.springframework.context.annotation.Scope;

@Scope("singleton")
public class BookService
{
    static int counter = 0;

    public BookService()
    {
        System.out.println("BookService Object Created -> " + ++counter);
    }
}