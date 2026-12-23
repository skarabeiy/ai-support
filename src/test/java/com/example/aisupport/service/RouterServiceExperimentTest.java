package com.example.aisupport.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RouterServiceExperimentTest {

    @Autowired
    private RouterService routerService;

    @Test
    public void classifyExperiment() {
        routerService.classify("1", "Хочу отменить B-102: сколько заплачу и что с деньгами, если вернуть вещь раньше срока?");
        routerService.classify("1", "Сколько штраф за отмену B-102 и можно ли продлить аренду?");
        routerService.classify("1", "Как полететь на Луну?");
    }
}
