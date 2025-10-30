package com.maomao;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {

        //callable接口实现多线程的方法:
        //1.创建Callable接口的实现类，并实现call()方法，该call()方法将作为线程执行体，
        //  并且有返回值。
        //2.创建Callable实现类的实例，使用FutureTask类来包装Callable对象，该FutureTask对象
        //  封装了该Callable对象的call()方法的返回值。
        //3.使用FutureTask对象作为Thread对象的target创建并启动新线程。
        //4.调用FutureTask对象的get()方法来获得子线程执行结束后的返回值。
        FutureTask<Integer> ft;
        ft = new FutureTask<>(() -> {
            int i = 0;
            while (i < 100) i++;
            System.out.println(i);
            return i;
        });
        new Thread(ft).start();
        //介绍下java反射机制
        //反射机制是指在运行时动态获取类的信息以及调用类的方法、属性等的机制。
        //它可以在运行时获取类的构造方法、字段、方法等信息，并且可以在运行时创建类的实例、调用类的方法、访问类的属性等。
        //反射机制在很多场景下都非常有用，比如动态代理、框架开发、插件系统等。
        //下面是一个简单的示例，演示了如何使用反射机制获取类的信息并创建类的实例：
        try {
            //获取类的Class对象
            Class<?> clazz = Class.forName("com.maomao.Main");
            //创建类的实例
            Object obj = clazz.newInstance();
            //调用类的方法
            Method method = clazz.getMethod("call");
            method.invoke(obj);
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | NoSuchMethodException |
                 InvocationTargetException e) {
            e.fillInStackTrace();
        }

    }
}