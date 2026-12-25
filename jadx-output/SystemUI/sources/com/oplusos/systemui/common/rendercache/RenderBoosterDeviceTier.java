package com.oplusos.systemui.common.rendercache;

import android.content.Context;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class RenderBoosterDeviceTier {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderBoosterDeviceTier[] $VALUES;
    public static final Companion Companion;
    public static final RenderBoosterDeviceTier HIGH;
    public static final RenderBoosterDeviceTier LOW;
    public static final RenderBoosterDeviceTier MEDIUM;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public final RenderBoosterDeviceTier resolveDeviceTier(Context context) {
            return ScrimUtil.isHighGaussianLevel(context) ? RenderBoosterDeviceTier.HIGH : ScrimUtil.isMiddleGaussianLevel(context) ? RenderBoosterDeviceTier.MEDIUM : ScrimUtil.isLowGaussianLevel(context, false) ? RenderBoosterDeviceTier.LOW : RenderBoosterDeviceTier.HIGH;
        }
    }

    static {
        RenderBoosterDeviceTier renderBoosterDeviceTier = new RenderBoosterDeviceTier() { // from class: com.oplusos.systemui.common.rendercache.RenderBoosterDeviceTier.HIGH
            private final RenderBoosterGroupStrategy groupStrategy = new ChunkGroupStrategy(Integer.MAX_VALUE, 1);

            @Override // com.oplusos.systemui.common.rendercache.RenderBoosterDeviceTier
            public RenderBoosterGroupStrategy getGroupStrategy() {
                return this.groupStrategy;
            }
        };
        HIGH = renderBoosterDeviceTier;
        RenderBoosterDeviceTier renderBoosterDeviceTier2 = new RenderBoosterDeviceTier() { // from class: com.oplusos.systemui.common.rendercache.RenderBoosterDeviceTier.MEDIUM
            private final RenderBoosterGroupStrategy groupStrategy = new ChunkGroupStrategy(5, 3);

            @Override // com.oplusos.systemui.common.rendercache.RenderBoosterDeviceTier
            public RenderBoosterGroupStrategy getGroupStrategy() {
                return this.groupStrategy;
            }
        };
        MEDIUM = renderBoosterDeviceTier2;
        RenderBoosterDeviceTier renderBoosterDeviceTier3 = new RenderBoosterDeviceTier() { // from class: com.oplusos.systemui.common.rendercache.RenderBoosterDeviceTier.LOW
            private final RenderBoosterGroupStrategy groupStrategy = new ChunkGroupStrategy(3, 5);

            @Override // com.oplusos.systemui.common.rendercache.RenderBoosterDeviceTier
            public RenderBoosterGroupStrategy getGroupStrategy() {
                return this.groupStrategy;
            }
        };
        LOW = renderBoosterDeviceTier3;
        RenderBoosterDeviceTier[] renderBoosterDeviceTierArr = {renderBoosterDeviceTier, renderBoosterDeviceTier2, renderBoosterDeviceTier3};
        $VALUES = renderBoosterDeviceTierArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderBoosterDeviceTierArr);
        Companion = new Companion();
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RenderBoosterDeviceTier valueOf(String str) {
        return (RenderBoosterDeviceTier) Enum.valueOf(RenderBoosterDeviceTier.class, str);
    }

    public static RenderBoosterDeviceTier[] values() {
        return (RenderBoosterDeviceTier[]) $VALUES.clone();
    }

    public abstract RenderBoosterGroupStrategy getGroupStrategy();
}
