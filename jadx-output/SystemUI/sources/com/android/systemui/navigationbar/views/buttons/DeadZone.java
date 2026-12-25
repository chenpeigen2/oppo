package com.android.systemui.navigationbar.views.buttons;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.FloatProperty;
import android.view.MotionEvent;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.views.NavigationBarView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DeadZone {
    public static final AnonymousClass1 FLASH_PROPERTY = new AnonymousClass1("DeadZoneFlash");
    public final AnonymousClass2 mDebugFlash;
    public int mDecay;
    public final int mDisplayId;
    public int mDisplayRotation;
    public float mFlashFrac = 0.0f;
    public int mHold;
    public long mLastPokeTime;
    public final NavigationBarController mNavBarController;
    public final NavigationBarView mNavigationBarView;
    public boolean mShouldFlash;
    public int mSizeMax;
    public int mSizeMin;
    public final boolean mUseDeadZone;
    public boolean mVertical;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.buttons.DeadZone$1, reason: invalid class name */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((DeadZone) obj).getFlash());
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((DeadZone) obj).setFlash(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.views.buttons.DeadZone$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ DeadZone this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ObjectAnimator.ofFloat(this.this$0, DeadZone.FLASH_PROPERTY, 1.0f, 0.0f).setDuration(150L).start();
        }
    }

    public DeadZone(NavigationBarView navigationBarView) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDebugFlash = anonymousClass2;
        this.mUseDeadZone = navigationBarView.getResources().getBoolean(R.bool.config_useDeadZone);
        this.mNavigationBarView = navigationBarView;
        this.mNavBarController = (NavigationBarController) Dependency.sDependency.getDependencyInner(NavigationBarController.class);
        this.mDisplayId = navigationBarView.getContext().getDisplayId();
        onConfigurationChanged(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFlash() {
        return this.mFlashFrac;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlash(float f) {
        this.mFlashFrac = f;
        this.mNavigationBarView.postInvalidate();
    }

    public final float getSize(long j) {
        int iM;
        int i = this.mSizeMax;
        if (i == 0) {
            return 0.0f;
        }
        long j2 = j - this.mLastPokeTime;
        int i2 = this.mHold;
        int i3 = this.mDecay;
        if (j2 > i2 + i3) {
            iM = this.mSizeMin;
        } else {
            if (j2 < i2) {
                return i;
            }
            float f = i;
            iM = (int) DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.mSizeMin, f, (j2 - i2) / i3, f);
        }
        return iM;
    }

    public final void onConfigurationChanged(int i) {
        if (this.mUseDeadZone) {
            this.mDisplayRotation = i;
            Resources resources = this.mNavigationBarView.getResources();
            this.mHold = resources.getInteger(R.integer.navigation_bar_deadzone_hold);
            this.mDecay = resources.getInteger(R.integer.navigation_bar_deadzone_decay);
            this.mSizeMin = resources.getDimensionPixelSize(R.dimen.navigation_bar_deadzone_size);
            this.mSizeMax = resources.getDimensionPixelSize(R.dimen.navigation_bar_deadzone_size_max);
            this.mVertical = resources.getInteger(R.integer.navigation_bar_deadzone_orientation) == 1;
            setFlashOnTouchCapture(resources.getBoolean(R.bool.config_dead_zone_flash));
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mUseDeadZone && motionEvent.getToolType(0) != 3) {
            int action = motionEvent.getAction();
            NavigationBarView navigationBarView = this.mNavigationBarView;
            if (action == 4) {
                this.mLastPokeTime = motionEvent.getEventTime();
                if (this.mShouldFlash) {
                    navigationBarView.postInvalidate();
                    return true;
                }
            } else if (action == 0) {
                ((NavigationBarControllerImpl) this.mNavBarController).touchAutoDim(this.mDisplayId);
                int size = (int) getSize(motionEvent.getEventTime());
                if (!this.mVertical ? motionEvent.getY() < size : !(this.mDisplayRotation != 3 ? motionEvent.getX() >= size : motionEvent.getX() <= navigationBarView.getWidth() - size)) {
                    motionEvent.getX();
                    motionEvent.getY();
                    if (this.mShouldFlash) {
                        navigationBarView.post(this.mDebugFlash);
                        navigationBarView.postInvalidate();
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void setFlashOnTouchCapture(boolean z) {
        if (this.mUseDeadZone) {
            this.mShouldFlash = z;
            this.mFlashFrac = 0.0f;
            this.mNavigationBarView.postInvalidate();
        }
    }
}
