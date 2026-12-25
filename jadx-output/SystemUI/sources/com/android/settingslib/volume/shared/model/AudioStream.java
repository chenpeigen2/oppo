package com.android.settingslib.volume.shared.model;

import android.media.AudioSystem;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AudioStream {
    public static final Companion Companion = new Companion();
    private static final Set<Integer> supportedStreamTypes = SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11});
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<Integer> getSupportedStreamTypes() {
            return AudioStream.supportedStreamTypes;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ AudioStream m5394boximpl(int i) {
        AudioStream audioStream = new AudioStream();
        audioStream.value = i;
        VarHandle.storeStoreFence();
        return audioStream;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static void m5395constructorimpl(int i) {
        if (supportedStreamTypes.contains(Integer.valueOf(i))) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unsupported stream="));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5396toStringimpl(int i) {
        return AudioSystem.streamToString(i);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AudioStream) && this.value == ((AudioStream) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m5396toStringimpl(this.value);
    }
}
