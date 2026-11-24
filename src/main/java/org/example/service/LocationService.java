package org.example.service;

import org.springframework.stereotype.Component;

@Component
public class LocationService
{
    public void selectMapLocation(String location)
    {
        System.out.println("Location selected: " + location);
    }
}