package com.hdfc.policy.factory;

import com.hdfc.policy.models.Policy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * Extensible PolicyFactory. New policy types can be registered without changing this class.
 */
public final class PolicyFactory {
    private static final Map<String, PolicyCreator> registry = new ConcurrentHashMap<>();

    @FunctionalInterface
    public interface PolicyCreator {
        Policy create(String policyId, double premiumAmount, int termYears);
    }

    public static void register(String type, PolicyCreator creator) {
        registry.put(type.toLowerCase(), creator);
    }

    public static Policy createPolicy(String type, String policyId, double premium, int termYears) {
        if (type == null) throw new IllegalArgumentException("type null");
        PolicyCreator creator = registry.get(type.toLowerCase());
        if (creator == null) throw new IllegalArgumentException("Unknown policy type: " + type);
        return creator.create(policyId, premium, termYears);
    }
}
