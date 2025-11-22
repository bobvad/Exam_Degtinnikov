package com.example.exems_degtinnikov;

import java.util.ArrayList;

public class PogodaContext {
    public static ArrayList<Wheather> All()
    {
        ArrayList<Wheather> Whethers = new ArrayList<>();
        Whethers.add(new Wheather("-8","Солнечная", "Понедельник"));
        Whethers.add(new Wheather("+2","Солнечная", "Вторник"));
        Whethers.add(new Wheather("+5","Дождливая", "Среда"));
        Whethers.add(new Wheather("0","Солнечная", "Четверг"));
        Whethers.add(new Wheather("+4","Пасмурно", "Пятница"));
        Whethers.add(new Wheather("+6","Солнечная", "Суббота"));
        Whethers.add(new Wheather("+10","Солнечная", "Воскресенье"));
        return Whethers;
    }
}
