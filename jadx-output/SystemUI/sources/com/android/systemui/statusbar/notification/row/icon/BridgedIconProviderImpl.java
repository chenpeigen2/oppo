package com.android.systemui.statusbar.notification.row.icon;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BridgedIconProviderImpl implements BridgedIconProvider {
    @Override // com.android.systemui.statusbar.notification.row.icon.BridgedIconProvider
    public Drawable getBridgedIcon(final Context context, Notification.BridgedNotificationMetadata bridgedNotificationMetadata) {
        Drawable drawableLoadDrawable = bridgedNotificationMetadata.getAppIcon().loadDrawable(context);
        if (drawableLoadDrawable == null) {
            return null;
        }
        BridgedIconProviderImpl$createPlateOverlayDrawable$1 bridgedIconProviderImpl$createPlateOverlayDrawable$1 = new BridgedIconProviderImpl$createPlateOverlayDrawable$1();
        Paint paint = new Paint();
        paint.setColor(context.getColor(R.color.white));
        paint.setAlpha(216);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        bridgedIconProviderImpl$createPlateOverlayDrawable$1.paint = paint;
        VarHandle.storeStoreFence();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(drawableLoadDrawable, bridgedIconProviderImpl$createPlateOverlayDrawable$1);
        Drawable drawable = context.getDrawable(R.drawable.ic_signal_wifi_transient_animation);
        final Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        listMutableListOf.add(new Drawable(context, drawableMutate) { // from class: com.android.systemui.statusbar.notification.row.icon.BridgedIconProviderImpl$createPositionedPhoneIconDrawable$1
            public final /* synthetic */ Drawable $phoneIcon;

            {
                this.$phoneIcon = drawableMutate;
                if (drawableMutate != null) {
                    drawableMutate.setTint(context.getColor(R.color.system_on_surface_variant_light));
                }
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                if (this.$phoneIcon == null) {
                    return;
                }
                Rect bounds = getBounds();
                float fWidth = bounds.width() / 2.0f;
                float f = fWidth / 3.0f;
                int i = (int) ((fWidth - f) * 0.8f);
                int iCenterX = bounds.centerX();
                int iCenterY = (((int) (bounds.centerY() + f)) + bounds.bottom) / 2;
                int i2 = i / 2;
                int i3 = iCenterX - i2;
                int i4 = iCenterY - i2;
                this.$phoneIcon.setBounds(i3, i4, i3 + i, i + i4);
                this.$phoneIcon.draw(canvas);
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i) {
                Drawable drawable2 = this.$phoneIcon;
                if (drawable2 != null) {
                    drawable2.setAlpha(i);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setTintList(ColorStateList colorStateList) {
            }
        });
        return new LayerDrawable((Drawable[]) listMutableListOf.toArray(new Drawable[0]));
    }
}
