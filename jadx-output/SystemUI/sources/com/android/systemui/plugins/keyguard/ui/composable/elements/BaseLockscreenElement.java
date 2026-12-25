package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.compose.animation.scene.Key;
import com.android.systemui.plugins.annotations.ProtectedBaseInterface;
import com.android.systemui.plugins.annotations.SimpleProperty;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedBaseInterface
/* loaded from: classes3.dex */
public interface BaseLockscreenElement {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ElementSource {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ElementSource[] $VALUES;
        private final int priority;
        public static final ElementSource STANDARD = new ElementSource("STANDARD", 0, 0);
        public static final ElementSource VENDOR = new ElementSource("VENDOR", 1, 1);
        public static final ElementSource DYNAMIC = new ElementSource("DYNAMIC", 2, 2);

        private static final /* synthetic */ ElementSource[] $values() {
            return new ElementSource[]{STANDARD, VENDOR, DYNAMIC};
        }

        static {
            ElementSource[] elementSourceArr$values = $values();
            $VALUES = elementSourceArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(elementSourceArr$values);
        }

        private ElementSource(String str, int i, int i2) {
            this.priority = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ElementSource valueOf(String str) {
            return (ElementSource) Enum.valueOf(ElementSource.class, str);
        }

        public static ElementSource[] values() {
            return (ElementSource[]) $VALUES.clone();
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    @SimpleProperty
    Context getContext();

    @SimpleProperty
    Key getKey();

    @SimpleProperty
    ElementSource getSource();
}
