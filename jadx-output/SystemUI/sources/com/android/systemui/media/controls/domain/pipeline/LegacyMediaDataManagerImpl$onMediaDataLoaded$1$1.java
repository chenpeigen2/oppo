package com.android.systemui.media.controls.domain.pipeline;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.media.MediaDataExtKt;
import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LegacyMediaDataManagerImpl$onMediaDataLoaded$1$1 implements Callable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ String $key;
    public /* synthetic */ String $oldKey;
    public /* synthetic */ String $reason;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Fragment$5$$ExternalSyntheticOutline0.m(this.$oldKey, ", data=", MediaDataExtKt.printInfo(this.$data, true), ExifInterface$$ExternalSyntheticOutline1.m("onMediaDataLoaded reason=", this.$reason, ", key=", this.$key, " , oldKey="));
    }
}
