package androidx.compose.ui.hapticfeedback;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HapticFeedbackType {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getConfirm-5zf0vsI, reason: not valid java name */
        public final int m3352getConfirm5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3366getConfirm5zf0vsI();
        }

        /* renamed from: getContextClick-5zf0vsI, reason: not valid java name */
        public final int m3353getContextClick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3367getContextClick5zf0vsI();
        }

        /* renamed from: getGestureEnd-5zf0vsI, reason: not valid java name */
        public final int m3354getGestureEnd5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3368getGestureEnd5zf0vsI();
        }

        /* renamed from: getGestureThresholdActivate-5zf0vsI, reason: not valid java name */
        public final int m3355getGestureThresholdActivate5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3369getGestureThresholdActivate5zf0vsI();
        }

        /* renamed from: getKeyboardTap-5zf0vsI, reason: not valid java name */
        public final int m3356getKeyboardTap5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3370getKeyboardTap5zf0vsI();
        }

        /* renamed from: getLongPress-5zf0vsI, reason: not valid java name */
        public final int m3357getLongPress5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3371getLongPress5zf0vsI();
        }

        /* renamed from: getReject-5zf0vsI, reason: not valid java name */
        public final int m3358getReject5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3372getReject5zf0vsI();
        }

        /* renamed from: getSegmentFrequentTick-5zf0vsI, reason: not valid java name */
        public final int m3359getSegmentFrequentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3373getSegmentFrequentTick5zf0vsI();
        }

        /* renamed from: getSegmentTick-5zf0vsI, reason: not valid java name */
        public final int m3360getSegmentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3374getSegmentTick5zf0vsI();
        }

        /* renamed from: getTextHandleMove-5zf0vsI, reason: not valid java name */
        public final int m3361getTextHandleMove5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3375getTextHandleMove5zf0vsI();
        }

        /* renamed from: getToggleOff-5zf0vsI, reason: not valid java name */
        public final int m3362getToggleOff5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3376getToggleOff5zf0vsI();
        }

        /* renamed from: getToggleOn-5zf0vsI, reason: not valid java name */
        public final int m3363getToggleOn5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3377getToggleOn5zf0vsI();
        }

        /* renamed from: getVirtualKey-5zf0vsI, reason: not valid java name */
        public final int m3364getVirtualKey5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m3378getVirtualKey5zf0vsI();
        }

        public final List<HapticFeedbackType> values() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new HapticFeedbackType[]{HapticFeedbackType.m3350boximpl(m3352getConfirm5zf0vsI()), HapticFeedbackType.m3350boximpl(m3353getContextClick5zf0vsI()), HapticFeedbackType.m3350boximpl(m3354getGestureEnd5zf0vsI()), HapticFeedbackType.m3350boximpl(m3355getGestureThresholdActivate5zf0vsI()), HapticFeedbackType.m3350boximpl(m3356getKeyboardTap5zf0vsI()), HapticFeedbackType.m3350boximpl(m3357getLongPress5zf0vsI()), HapticFeedbackType.m3350boximpl(m3358getReject5zf0vsI()), HapticFeedbackType.m3350boximpl(m3359getSegmentFrequentTick5zf0vsI()), HapticFeedbackType.m3350boximpl(m3360getSegmentTick5zf0vsI()), HapticFeedbackType.m3350boximpl(m3361getTextHandleMove5zf0vsI()), HapticFeedbackType.m3350boximpl(m3362getToggleOff5zf0vsI()), HapticFeedbackType.m3350boximpl(m3363getToggleOn5zf0vsI()), HapticFeedbackType.m3350boximpl(m3364getVirtualKey5zf0vsI())});
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ HapticFeedbackType m3350boximpl(int i) {
        HapticFeedbackType hapticFeedbackType = new HapticFeedbackType();
        hapticFeedbackType.value = i;
        VarHandle.storeStoreFence();
        return hapticFeedbackType;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3351toStringimpl(int i) {
        Companion companion = Companion;
        return i == companion.m3352getConfirm5zf0vsI() ? "Confirm" : i == companion.m3353getContextClick5zf0vsI() ? "ContextClick" : i == companion.m3354getGestureEnd5zf0vsI() ? "GestureEnd" : i == companion.m3355getGestureThresholdActivate5zf0vsI() ? "GestureThresholdActivate" : i == companion.m3356getKeyboardTap5zf0vsI() ? "KeyboardTap" : i == companion.m3357getLongPress5zf0vsI() ? "LongPress" : i == companion.m3358getReject5zf0vsI() ? "Reject" : i == companion.m3359getSegmentFrequentTick5zf0vsI() ? "SegmentFrequentTick" : i == companion.m3360getSegmentTick5zf0vsI() ? "SegmentTick" : i == companion.m3361getTextHandleMove5zf0vsI() ? "TextHandleMove" : i == companion.m3362getToggleOff5zf0vsI() ? "ToggleOff" : i == companion.m3363getToggleOn5zf0vsI() ? "ToggleOn" : i == companion.m3364getVirtualKey5zf0vsI() ? "VirtualKey" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HapticFeedbackType) && this.value == ((HapticFeedbackType) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3351toStringimpl(this.value);
    }
}
