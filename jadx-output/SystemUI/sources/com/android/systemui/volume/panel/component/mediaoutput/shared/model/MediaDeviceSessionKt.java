package com.android.systemui.volume.panel.component.mediaoutput.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MediaDeviceSessionKt {
    public static final boolean isTheSameSession(MediaDeviceSession mediaDeviceSession, MediaDeviceSession mediaDeviceSession2) {
        return Intrinsics.areEqual(mediaDeviceSession.getSessionToken(), mediaDeviceSession2 != null ? mediaDeviceSession2.getSessionToken() : null);
    }
}
