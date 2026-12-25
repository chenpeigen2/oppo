package com.oplus.systemui.statusbar.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.statusbar.phone.OplusStatusBarIcon;
import com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatIconView extends StatusBarIconView implements ConfigurationController.ConfigurationListener, Dumpable, CoordAnimIcon {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StatIconView";
    public float darkIntensity;
    private Drawable foreDrawable;
    public int iconTint;
    public int layoutLeft;
    private final ArrayList<Rect> tintAreas;
    public float transXForCoord;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public StatIconView(Context context, String str, boolean z) {
        super(context, str, null, z);
        this.tintAreas = new ArrayList<>();
        this.iconTint = -1;
        this.layoutLeft = -1;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("StatIconView state: ");
        printWriter.println("  view: " + this);
        printWriter.println("  slot: " + getSlot());
        printWriter.println("  vis: " + getVisibility());
        printWriter.println("  location: " + getLocationOnScreen()[0]);
        printWriter.println("  width: " + getWidth());
        printWriter.println("  alpha: " + getAlpha());
        printWriter.println("  scale: " + getScaleX());
        printWriter.println("  transitionX: " + getTranslationX());
        printWriter.println("  transXForCoord: " + getTransXForCoord());
        Object tag = getTag(R.id.status_bar_view_state_tag);
        StatusIconContainer.StatusIconState statusIconState = tag instanceof StatusIconContainer.StatusIconState ? (StatusIconContainer.StatusIconState) tag : null;
        if (statusIconState != null) {
            statusIconState.dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.statusbar.StatusBarIconView, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public float getTransXForCoord() {
        return this.transXForCoord;
    }

    @Override // com.android.systemui.statusbar.StatusBarIconView, com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public void onDarkChanged(ArrayList<Rect> arrayList, float f, int i) {
        this.iconTint = i;
        this.darkIntensity = f;
        this.tintAreas.clear();
        this.tintAreas.addAll(arrayList);
        super.onDarkChanged(arrayList, f, i);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
        reloadDimens();
        updateDrawable(true);
        maybeUpdateIconScaleDimens();
    }

    @Override // com.android.systemui.statusbar.StatusBarIconView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getTransXForCoord() == 0.0f) {
            onDrawOriginal(canvas);
            return;
        }
        canvas.save();
        canvas.translate(getTransXForCoord(), 0.0f);
        onDrawOriginal(canvas);
        canvas.restore();
    }

    public final void onDrawOriginal(Canvas canvas) {
        if (getIconAppearAmount() == 0.0f) {
            super.onDraw(canvas);
            return;
        }
        Drawable drawable = this.foreDrawable;
        if (drawable != null) {
            int saveCount = canvas.getSaveCount();
            canvas.save();
            if (getImageMatrix() != null) {
                canvas.concat(getImageMatrix());
            }
            drawable.setBounds(getDrawable().copyBounds());
            drawable.draw(canvas);
            canvas.restoreToCount(saveCount);
        }
        super.onDraw(canvas);
    }

    @Override // com.android.systemui.statusbar.StatusBarIconView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int[] locationOnScreen = getLocationOnScreen();
        if (locationOnScreen != null) {
            if (!(locationOnScreen.length == 0)) {
                int i5 = this.layoutLeft;
                int i6 = locationOnScreen[0];
                if (i5 != i6) {
                    this.layoutLeft = i6;
                    super.onDarkChanged((ArrayList) CollectionsKt___CollectionsKt.toMutableList((Collection) this.tintAreas), this.darkIntensity, this.iconTint);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onMovedToDisplay(int i, Configuration configuration) {
        super.onMovedToDisplay(i, configuration);
    }

    @Override // com.android.systemui.statusbar.StatusBarIconView
    public boolean set(StatusBarIcon statusBarIcon) {
        int foreDrawableResId = statusBarIcon instanceof OplusStatusBarIcon ? ((OplusStatusBarIcon) statusBarIcon).getForeDrawableResId() : -1;
        if (foreDrawableResId != (getStatusBarIcon() instanceof OplusStatusBarIcon ? ((OplusStatusBarIcon) getStatusBarIcon()).getForeDrawableResId() : -1)) {
            this.foreDrawable = foreDrawableResId != -1 ? getContext().getDrawable(foreDrawableResId) : null;
            invalidate();
        }
        return super.set(statusBarIcon);
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public void setTransXForCoord(float f) {
        if (this.transXForCoord == f) {
            return;
        }
        this.transXForCoord = f;
        invalidate();
    }
}
