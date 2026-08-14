package com.example.washim_cityy.pojo;

public class Heritage
{
    private final String image;
    String id,name,description,location;



    public Heritage(String id, String image, String name, String description, String location)
    {
        this.id = id;
        this.image = image;
        this.name = name;
        this.description = description;
        this.location = location;



    }

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }
}
