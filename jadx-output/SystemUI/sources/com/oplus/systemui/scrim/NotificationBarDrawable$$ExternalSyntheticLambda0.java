package com.oplus.systemui.scrim;

import android.graphics.Paint;
import com.android.systemui.R;
import com.oplus.systemui.scrim.NotificationBarDrawable;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationBarDrawable$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationBarDrawable f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationBarDrawable notificationBarDrawable = this.f$0;
        NotificationBarDrawable.Companion companion = NotificationBarDrawable.Companion;
        Paint paint = new Paint();
        paint.setColor(notificationBarDrawable.context.getColor(R.color.notification_scrim_handle_color));
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }
}
