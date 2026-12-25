package com.oplus.posteffect.agsl;

import com.oplus.posteffect.util.Log;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShaderStringCache {
    public static final ShaderStringCache INSTANCE = new ShaderStringCache();
    private static final Map<ShaderStringCacheKey, String> cache = Collections.synchronizedMap(new LinkedHashMap<ShaderStringCacheKey, String>() { // from class: com.oplus.posteffect.agsl.ShaderStringCache$cache$1
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof ShaderStringCacheKey) {
                return super.containsKey((ShaderStringCacheKey) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof String) {
                return super.containsValue((String) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set entrySet() {
            return getEntries();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof ShaderStringCacheKey) {
                return (String) super.get((ShaderStringCacheKey) obj);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<ShaderStringCacheKey, String>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<ShaderStringCacheKey> getKeys() {
            return super.keySet();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof ShaderStringCacheKey) ? obj2 : (String) super.getOrDefault((ShaderStringCacheKey) obj, (String) obj2);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<String> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof ShaderStringCacheKey) && (obj2 instanceof String)) {
                return super.remove((ShaderStringCacheKey) obj, (String) obj2);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<ShaderStringCacheKey, String> entry) {
            boolean z = getSize() > 10;
            if (z) {
                Log.w("BlurDrawableShaderBaseString", "shader cache evicting eldest entry, size " + getSize() + " > 10");
            }
            return z;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection values() {
            return getValues();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof ShaderStringCacheKey) {
                return (String) super.remove((ShaderStringCacheKey) obj);
            }
            return null;
        }
    });

    public final String get(ShaderStringCacheKey shaderStringCacheKey) {
        return cache.get(shaderStringCacheKey);
    }

    public final void put(ShaderStringCacheKey shaderStringCacheKey, String str) {
        cache.put(shaderStringCacheKey, str);
    }
}
