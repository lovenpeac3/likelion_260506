package com.cbnuccc.cbnuccc.Config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@ConfigurationProperties(prefix = "supabase")
@RequiredArgsConstructor
@Getter
public class SupabaseProperties {
    private final String url;
    private final String key;
}
