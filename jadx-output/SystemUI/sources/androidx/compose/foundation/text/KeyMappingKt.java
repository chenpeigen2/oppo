package androidx.compose.foundation.text;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyMappingKt {
    private static final KeyMapping defaultKeyMapping;

    static {
        KeyMapping keyMappingM698commonKeyMappingVSD1kLU = m698commonKeyMappingVSD1kLU(KeyModifiers.Companion.m724getCtrlAuQ4EfA());
        KeyMappingKt$defaultKeyMapping$1$1 keyMappingKt$defaultKeyMapping$1$1 = new KeyMappingKt$defaultKeyMapping$1$1();
        keyMappingKt$defaultKeyMapping$1$1.$common = keyMappingM698commonKeyMappingVSD1kLU;
        VarHandle.storeStoreFence();
        defaultKeyMapping = keyMappingKt$defaultKeyMapping$1$1;
    }

    /* renamed from: commonKeyMapping-VSD1kLU, reason: not valid java name */
    public static final KeyMapping m698commonKeyMappingVSD1kLU(int i) {
        KeyMappingKt$commonKeyMapping$1 keyMappingKt$commonKeyMapping$1 = new KeyMappingKt$commonKeyMapping$1();
        keyMappingKt$commonKeyMapping$1.$systemShortcutModifiers = i;
        VarHandle.storeStoreFence();
        return keyMappingKt$commonKeyMapping$1;
    }

    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }
}
