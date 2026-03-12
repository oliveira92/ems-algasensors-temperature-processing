package com.algaworks.algasensors.temperature.processing;

import org.junit.jupiter.api.Test;

import java.util.UUID;

public class UUIDv7Test {

    @Test
    void shouldGenerateUUIDv7() {
        UUID uuid1 = Idgenerator.generateTimeBasedUUID();
        UUID uuid2 = Idgenerator.generateTimeBasedUUID();
        UUID uuid3 = Idgenerator.generateTimeBasedUUID();
        UUID uuid4 = Idgenerator.generateTimeBasedUUID();

        System.out.println(uuid1);
        System.out.println(uuid2);
        System.out.println(uuid3);
        System.out.println(uuid4);

    }

}
