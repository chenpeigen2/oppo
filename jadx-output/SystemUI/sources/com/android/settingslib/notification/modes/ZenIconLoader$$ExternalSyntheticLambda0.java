package com.android.settingslib.notification.modes;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ZenIconLoader$$ExternalSyntheticLambda0 implements AsyncFunction {
    public /* synthetic */ ZenIconLoader f$0;
    public /* synthetic */ ZenIcon.Key f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ ZenMode f$3;

    @Override // com.google.common.util.concurrent.AsyncFunction
    public final ListenableFuture apply(Object obj) {
        ZenIconLoader zenIconLoader = this.f$0;
        ZenIcon.Key key = this.f$1;
        Context context = this.f$2;
        ZenMode zenMode = this.f$3;
        Drawable drawable = (Drawable) obj;
        zenIconLoader.getClass();
        if (drawable != null) {
            return Futures.immediateFuture(new ZenIcon(key, drawable));
        }
        int type = zenMode.getType();
        ImmutableMap immutableMap = ZenIconKeys.TYPE_DEFAULTS;
        Integer numValueOf = Integer.valueOf(type);
        Object obj2 = ZenIconKeys.FOR_UNEXPECTED_TYPE;
        Object obj3 = immutableMap.get(numValueOf);
        if (obj3 != null) {
            obj2 = obj3;
        }
        ZenIcon.Key key2 = (ZenIcon.Key) obj2;
        FluentFuture fluentFutureFrom = FluentFuture.from(zenIconLoader.loadIcon(context, key2, false));
        ZenIconLoader$$ExternalSyntheticLambda1 zenIconLoader$$ExternalSyntheticLambda1 = new ZenIconLoader$$ExternalSyntheticLambda1(0);
        zenIconLoader$$ExternalSyntheticLambda1.f$1 = key2;
        VarHandle.storeStoreFence();
        return Futures.transform(fluentFutureFrom, zenIconLoader$$ExternalSyntheticLambda1, MoreExecutors.directExecutor());
    }
}
