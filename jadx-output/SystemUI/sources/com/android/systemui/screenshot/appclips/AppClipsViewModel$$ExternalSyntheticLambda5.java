package com.android.systemui.screenshot.appclips;

import com.google.common.base.Function;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda5 implements Function {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ Set f$1;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        AppClipsViewModel appClipsViewModel = this.f$0;
        Set set = this.f$1;
        appClipsViewModel.getClass();
        Stream stream = ((List) obj).stream();
        AppClipsViewModel$$ExternalSyntheticLambda8 appClipsViewModel$$ExternalSyntheticLambda8 = new AppClipsViewModel$$ExternalSyntheticLambda8();
        appClipsViewModel$$ExternalSyntheticLambda8.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda8.f$1 = set;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream.filter(appClipsViewModel$$ExternalSyntheticLambda8);
        AppClipsViewModel$$ExternalSyntheticLambda9 appClipsViewModel$$ExternalSyntheticLambda9 = new AppClipsViewModel$$ExternalSyntheticLambda9(0);
        appClipsViewModel$$ExternalSyntheticLambda9.f$0 = appClipsViewModel;
        VarHandle.storeStoreFence();
        Stream map = streamFilter.map(appClipsViewModel$$ExternalSyntheticLambda9);
        AppClipsViewModel$$ExternalSyntheticLambda9 appClipsViewModel$$ExternalSyntheticLambda92 = new AppClipsViewModel$$ExternalSyntheticLambda9(1);
        appClipsViewModel$$ExternalSyntheticLambda92.f$0 = appClipsViewModel;
        VarHandle.storeStoreFence();
        return map.map(appClipsViewModel$$ExternalSyntheticLambda92).toList();
    }
}
