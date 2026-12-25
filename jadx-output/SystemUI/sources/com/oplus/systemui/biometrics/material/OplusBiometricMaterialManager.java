package com.oplus.systemui.biometrics.material;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricMaterialManager implements OnMaterialStateChangeListener {
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new OplusBiometricMaterialManager$$ExternalSyntheticLambda0());
    public volatile boolean blurEffectEnabled;
    public volatile boolean initialized;
    public volatile int materialStateObserverFlags;
    public volatile boolean materialVersionSupported;
    public volatile boolean spotLightEffectEnabled;
    public volatile boolean strokeEffectEnabled;
    private final CopyOnWriteArrayList<OnMaterialStrokeChangedListener> strokeListeners = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final OplusBiometricMaterialManager getInstance() {
            return (OplusBiometricMaterialManager) OplusBiometricMaterialManager.instance$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMaterialStrokeChangedListener {
        void onMaterialStrokeChanged();
    }

    public static final OplusBiometricMaterialManager getInstance() {
        return Companion.getInstance();
    }

    public final void addOnMaterialStrokeChangedListener(OnMaterialStrokeChangedListener onMaterialStrokeChangedListener) {
        this.strokeListeners.add(onMaterialStrokeChangedListener);
        onMaterialStrokeChangedListener.onMaterialStrokeChanged();
    }

    public final void applyPinSimpleLockSurface(View view) {
        view.setBackgroundColor(resolvePanelSurfaceColor(view.getContext()));
    }

    public final synchronized void ensureInitialized(Context context) {
        if (this.initialized) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        if ((this.materialStateObserverFlags & 3) != 3) {
            COUIMaterialStateManager.INSTANCE.registerMaterialStateObserver(applicationContext, 3);
            this.materialStateObserverFlags |= 3;
        }
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        cOUIMaterialStateManager.addOnMaterialStateChangedListener(this);
        this.materialVersionSupported = COUIMaterialStateManager.materialVersionCheck();
        this.strokeEffectEnabled = COUIMaterialStateManager.MATERIAL_STROKE_ENABLE;
        this.blurEffectEnabled = COUIMaterialStateManager.MATERIAL_BLUR_ENABLE;
        this.spotLightEffectEnabled = cOUIMaterialStateManager.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release();
        Iterator<T> it = this.strokeListeners.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.initialized = true;
    }

    public final boolean isMaterialStrokeEnabled() {
        return this.materialVersionSupported && this.strokeEffectEnabled;
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public CharSequence onDump() {
        boolean z = this.initialized;
        int i = this.materialStateObserverFlags;
        boolean z2 = this.materialVersionSupported;
        boolean z3 = this.strokeEffectEnabled;
        boolean z4 = this.blurEffectEnabled;
        boolean z5 = this.spotLightEffectEnabled;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("OplusBiometricMaterialManager: initialized=", i, " observerFlags=", " versionOk=", z);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" stroke=", " blur=", sbM, z2, z3);
        return KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, z4, " spotlight=", z5);
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 1) {
            this.strokeEffectEnabled = z;
            Iterator<T> it = this.strokeListeners.iterator();
            if (it.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
            }
            return;
        }
        if (i == 2) {
            this.blurEffectEnabled = z;
        } else {
            if (i != 4) {
                return;
            }
            this.spotLightEffectEnabled = z;
        }
    }

    public final void removeOnMaterialStrokeChangedListener(OnMaterialStrokeChangedListener onMaterialStrokeChangedListener) {
        this.strokeListeners.remove(onMaterialStrokeChangedListener);
    }

    public final int resolvePanelSurfaceColor(Context context) {
        if (isMaterialStrokeEnabled()) {
            return 0;
        }
        return context.getColor(R.color.oplus_biometric_panel_bg_color);
    }
}
