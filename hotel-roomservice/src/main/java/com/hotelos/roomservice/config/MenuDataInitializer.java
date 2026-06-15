package com.hotelos.roomservice.config;

import com.hotelos.roomservice.model.MenuItem;
import com.hotelos.roomservice.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class MenuDataInitializer implements CommandLineRunner {

    private final MenuItemRepository menuItemRepository;

    @Override
    public void run(String... args) {
        if (menuItemRepository.count() > 0) return;

        // Nonushta
        menuItemRepository.save(MenuItem.builder().name("Qora choy").category("Ichimliklar").price(new BigDecimal("5.00")).available(true).description("Issiq qora choy").build());
        menuItemRepository.save(MenuItem.builder().name("Ko'k choy").category("Ichimliklar").price(new BigDecimal("5.00")).available(true).description("Issiq ko'k choy").build());
        menuItemRepository.save(MenuItem.builder().name("Qahva").category("Ichimliklar").price(new BigDecimal("8.00")).available(true).description("Espresso qahva").build());
        menuItemRepository.save(MenuItem.builder().name("Apelsin sharbati").category("Ichimliklar").price(new BigDecimal("7.00")).available(true).description("Yangi siqilgan sharbat").build());
        menuItemRepository.save(MenuItem.builder().name("Mineral suv").category("Ichimliklar").price(new BigDecimal("3.00")).available(true).description("Sovuq mineral suv").build());

        // Taomlar
        menuItemRepository.save(MenuItem.builder().name("Tuxum qaynatilgan").category("Nonushta").price(new BigDecimal("6.00")).available(true).description("Ikki dona qaynatilgan tuxum").build());
        menuItemRepository.save(MenuItem.builder().name("Omlet").category("Nonushta").price(new BigDecimal("10.00")).available(true).description("Sabzavotli omlet").build());
        menuItemRepository.save(MenuItem.builder().name("Sandvich").category("Nonushta").price(new BigDecimal("12.00")).available(true).description("Tovuq va sabzavotli sandvich").build());
        menuItemRepository.save(MenuItem.builder().name("Plov").category("Asosiy taomlar").price(new BigDecimal("18.00")).available(true).description("O'zbek milliy taomi").build());
        menuItemRepository.save(MenuItem.builder().name("Lag'mon").category("Asosiy taomlar").price(new BigDecimal("15.00")).available(true).description("Uy qo'lda yasalgan lag'mon").build());
        menuItemRepository.save(MenuItem.builder().name("Sho'rva").category("Asosiy taomlar").price(new BigDecimal("12.00")).available(true).description("Go'shtli sho'rva").build());
        menuItemRepository.save(MenuItem.builder().name("Kabob").category("Asosiy taomlar").price(new BigDecimal("20.00")).available(true).description("Qo'y go'shti kabob").build());

        // Desert
        menuItemRepository.save(MenuItem.builder().name("Tort").category("Desertlar").price(new BigDecimal("9.00")).available(true).description("Shokoladli tort").build());
        menuItemRepository.save(MenuItem.builder().name("Meva salatasi").category("Desertlar").price(new BigDecimal("8.00")).available(true).description("Mavsumiy mevalar").build());

        log.info("✅ Menu yaratildi — {} ta taom", menuItemRepository.count());
    }
}