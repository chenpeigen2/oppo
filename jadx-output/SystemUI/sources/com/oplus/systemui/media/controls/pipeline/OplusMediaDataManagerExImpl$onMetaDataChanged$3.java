package com.oplus.systemui.media.controls.pipeline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaDataManagerExImpl$onMetaDataChanged$3 implements Callable {
    public /* synthetic */ String $key;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("onMetaDataChanged(MediaStyle) key=", this.$key);
            case 1:
                return Bundler$$ExternalSyntheticOutline0.m("debug: createActionsFromNotification media --key=", this.$key, ", not current user}");
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("debug: getArtWorkIconByMediaMetaData: artWorkIcon is null, packageName=", this.$key);
        }
    }
}
