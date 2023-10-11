package com.example.cs2340c_team22;

import org.junit.Test;

import static org.junit.Assert.*;

import com.example.cs2340c_team22.models.ConfigModel;
public class AnanyaUnitTests {
    @Test
    public void name_isNull() {
        ConfigModel test = ConfigModel.getInstance();
        boolean returnedName = test.setPlayerName(null);
        assertEquals(false, returnedName);
    }
    @Test
    public void name_isWhiteSpace() {
        ConfigModel test = ConfigModel.getInstance();
        boolean returnedName = test.setPlayerName("");
        assertEquals(false, returnedName);
    }
}