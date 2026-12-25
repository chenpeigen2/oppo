package com.android.systemui.statusbar.notification.collection.render;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleBarn$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleEntry f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String key;
        String str;
        int i = this.$r8$classId;
        BundleEntry bundleEntry = this.f$0;
        switch (i) {
            case 0:
                key = bundleEntry.getKey();
                str = "inflateBundleEntry: ";
                break;
            case 1:
                key = bundleEntry.getKey();
                str = "already in map: ";
                break;
            case 2:
                key = bundleEntry.getKey();
                str = "calling inflate: ";
                break;
            default:
                key = bundleEntry.getKey();
                str = "finished inflating: ";
                break;
        }
        return FileProvider$$ExternalSyntheticOutline0.m(str, key);
    }
}
