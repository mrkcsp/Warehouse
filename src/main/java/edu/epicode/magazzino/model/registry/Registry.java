package edu.epicode.magazzino.model.registry;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Generic name-object index used by WarehouseService
 * for categories, Keys are case-insensitive.
 */
public class Registry<T> {

        private final Map<String, T> byName = new HashMap<>();

        public void register(String name, T item) {
            byName.put(name.toLowerCase(), item);
        }

        public Optional<T> find(String name) {
            return Optional.ofNullable(byName.get(name.toLowerCase()));
        }

        public boolean contains(String name) {
            return byName.containsKey(name.toLowerCase());
        }
    }
