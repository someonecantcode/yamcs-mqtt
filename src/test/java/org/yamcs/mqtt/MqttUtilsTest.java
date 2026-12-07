package org.yamcs.mqtt;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.junit.jupiter.api.Test;
import org.yamcs.YConfiguration;

class MqttUtilsTest {

    @Test
    void cleanSessionDefaultsToTrue() {
        assertTrue(options(new HashMap<>()).isCleanSession());
    }

    @Test
    void cleanSessionCanBeDisabled() {
        Map<String, Object> config = new HashMap<>();
        config.put("cleanSession", false);
        assertFalse(options(config).isCleanSession());
    }

    static MqttConnectOptions options(Map<String, Object> config) {
        config.putIfAbsent("brokers", List.of("tcp://localhost:1883"));
        config.putIfAbsent("autoReconnect", true);
        config.putIfAbsent("connectionTimeoutSecs", 5);
        config.putIfAbsent("keepAliveSecs", 60);
        return MqttUtils.getConnectionOptions(YConfiguration.wrap(config));
    }
}
