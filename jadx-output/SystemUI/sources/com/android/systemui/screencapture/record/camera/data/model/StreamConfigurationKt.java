package com.android.systemui.screencapture.record.camera.data.model;

import com.android.systemui.util.SizeExtKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StreamConfigurationKt {
    public static final boolean isValid(StreamConfiguration streamConfiguration) {
        return (SizeExtKt.isEmpty(streamConfiguration.getCameraStreamSize()) || SizeExtKt.isEmpty(streamConfiguration.getOutputStreamSize())) ? false : true;
    }
}
