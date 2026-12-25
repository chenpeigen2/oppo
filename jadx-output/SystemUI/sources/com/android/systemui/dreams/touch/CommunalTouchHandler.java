package com.android.systemui.dreams.touch;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;
import javax.inject.Provider;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class CommunalTouchHandler implements TouchHandler {
    public final Optional mCentralSurfaces;
    public final ArrayList mFlows;
    public final int mInitiationWidth;
    final Consumer<Boolean> mIsCommunalAvailableCallback;
    public Boolean mIsEnabled = Boolean.FALSE;
    public int mLayoutDirection;
    final Consumer<Integer> mLayoutDirectionCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.touch.CommunalTouchHandler$1, reason: invalid class name */
    public final class AnonymousClass1 extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return true;
        }
    }

    public CommunalTouchHandler(Optional<CentralSurfaces> optional, int i, CommunalInteractor communalInteractor, ConfigurationInteractor configurationInteractor, SceneInteractor sceneInteractor, KeyguardInteractor keyguardInteractor, Optional<Provider> optional2, Lifecycle lifecycle) {
        ArrayList arrayList = new ArrayList();
        this.mFlows = arrayList;
        this.mLayoutDirection = 0;
        CommunalTouchHandler$$ExternalSyntheticLambda0 communalTouchHandler$$ExternalSyntheticLambda0 = new CommunalTouchHandler$$ExternalSyntheticLambda0(0);
        communalTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsCommunalAvailableCallback = communalTouchHandler$$ExternalSyntheticLambda0;
        CommunalTouchHandler$$ExternalSyntheticLambda0 communalTouchHandler$$ExternalSyntheticLambda02 = new CommunalTouchHandler$$ExternalSyntheticLambda0(1);
        communalTouchHandler$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLayoutDirectionCallback = communalTouchHandler$$ExternalSyntheticLambda02;
        this.mInitiationWidth = i;
        this.mCentralSurfaces = optional;
        arrayList.add(JavaAdapterKt.collectFlow(lifecycle, BooleanFlowOperators.allOf(communalInteractor.isCommunalAvailable(), keyguardInteractor.isKeyguardShowing()), communalTouchHandler$$ExternalSyntheticLambda0));
        arrayList.add(JavaAdapterKt.collectFlow(lifecycle, configurationInteractor.getLayoutDirection(), communalTouchHandler$$ExternalSyntheticLambda02));
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void getTouchInitiationRegion(Rect rect, Region region, Rect rect2) {
        Rect rect3 = new Rect(rect);
        int iWidth = rect3.width() - this.mInitiationWidth;
        if (this.mLayoutDirection == 0) {
            rect3.inset(iWidth, 0, 0, 0);
        } else {
            rect3.inset(0, 0, iWidth, 0);
        }
        region.op(rect3, Region.Op.UNION);
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final Boolean isEnabled() {
        return this.mIsEnabled;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onDestroy() {
        ArrayList arrayList = this.mFlows;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Job) obj).cancel(new CancellationException());
        }
        this.mFlows.clear();
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onSessionStart(TouchHandler.TouchSession touchSession) {
        if (this.mIsEnabled.booleanValue()) {
            Optional optional = this.mCentralSurfaces;
            CommunalTouchHandler$$ExternalSyntheticLambda2 communalTouchHandler$$ExternalSyntheticLambda2 = new CommunalTouchHandler$$ExternalSyntheticLambda2();
            communalTouchHandler$$ExternalSyntheticLambda2.f$0 = this;
            communalTouchHandler$$ExternalSyntheticLambda2.f$1 = touchSession;
            VarHandle.storeStoreFence();
            optional.ifPresent(communalTouchHandler$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public void setIsEnabled(Boolean bool) {
        this.mIsEnabled = bool;
    }
}
