package com.android.systemui.media.controls.ui.view;

import android.content.res.ColorStateList;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.media.controls.ui.animation.MediaColorSchemesKt;
import com.android.systemui.monet.ColorScheme;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class GutsViewHolder {
    public static final Companion Companion = new Companion();
    private static final Set<Integer> ids = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(R.id.remove_text), Integer.valueOf(R.id.cancel), Integer.valueOf(R.id.dismiss), Integer.valueOf(R.id.settings)});
    private final View cancel;
    private final TextView cancelText;
    private ColorScheme colorScheme;
    private final ViewGroup dismiss;
    private final TextView dismissText;
    private final TextView gutsText;
    public boolean isDismissible = true;
    private final ImageButton settings;
    private Integer textColorFixed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<Integer> getIds() {
            return GutsViewHolder.ids;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.view.GutsViewHolder$marquee$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $start;
        public /* synthetic */ GutsViewHolder this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.getGutsText().setSelected(this.$start);
        }
    }

    public GutsViewHolder(View view) {
        this.gutsText = (TextView) view.requireViewById(R.id.remove_text);
        this.cancel = view.requireViewById(R.id.cancel);
        this.cancelText = (TextView) view.requireViewById(R.id.cancel_text);
        this.dismiss = (ViewGroup) view.requireViewById(R.id.dismiss);
        this.dismissText = (TextView) view.requireViewById(R.id.dismiss_text);
        this.settings = (ImageButton) view.requireViewById(R.id.settings);
    }

    private final void setOnPrimaryColor(int i) {
        this.dismissText.setTextColor(i);
        if (this.isDismissible) {
            return;
        }
        this.cancelText.setTextColor(i);
    }

    private final void setPrimaryColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.dismissText.setBackgroundTintList(colorStateListValueOf);
        this.cancelText.setBackgroundTintList(colorStateListValueOf);
    }

    public final View getCancel() {
        return this.cancel;
    }

    public final TextView getCancelText() {
        return this.cancelText;
    }

    public final ViewGroup getDismiss() {
        return this.dismiss;
    }

    public final TextView getDismissText() {
        return this.dismissText;
    }

    public final TextView getGutsText() {
        return this.gutsText;
    }

    public final ImageButton getSettings() {
        return this.settings;
    }

    public void marquee(boolean z, long j, String str) {
        Handler handler = this.gutsText.getHandler();
        if (handler == null) {
            Log.d(str, "marquee while longPressText.getHandler() is null", new Exception());
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$start = z;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, j);
    }

    public void setColors(ColorScheme colorScheme) {
        this.colorScheme = colorScheme;
        Integer num = this.textColorFixed;
        if (num != null) {
            setTextColor(num.intValue());
        }
        setPrimaryColor(MediaColorSchemesKt.primaryFromScheme(colorScheme));
        setOnPrimaryColor(MediaColorSchemesKt.onPrimaryFromScheme(colorScheme));
    }

    public void setDismissible(boolean z) {
        if (this.isDismissible == z) {
            return;
        }
        this.isDismissible = z;
        ColorScheme colorScheme = this.colorScheme;
        if (colorScheme != null) {
            setColors(colorScheme);
        }
    }

    public final void setTextColor(int i) {
        this.textColorFixed = Integer.valueOf(i);
        this.gutsText.setTextColor(i);
        this.settings.setImageTintList(ColorStateList.valueOf(i));
        if (this.isDismissible) {
            this.cancelText.setTextColor(i);
        }
    }
}
