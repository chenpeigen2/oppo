package com.android.systemui.keyguard.ui.preview;

import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PreviewLifecycleObserver implements Handler.Callback, IBinder.DeathRecipient {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardRemotePreviewManager";
    public boolean isDestroyedOrDestroying;
    private final CoroutineDispatcher mainDispatcher;
    private Function1 onDestroy;
    private final KeyguardPreview preview;
    private KeyguardPreviewRenderer renderer;
    private final KeyguardPreviewRepository repository;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PreviewLifecycleObserver(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, KeyguardPreview keyguardPreview, Function1 function1) {
        this.scope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.preview = keyguardPreview;
        this.repository = keyguardPreview.getRepository();
        this.renderer = keyguardPreview.getRenderer();
        this.onDestroy = function1;
    }

    public static /* synthetic */ void getOnDestroy$annotations() {
    }

    public static /* synthetic */ void getRenderer$annotations() {
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        Function1 function1 = this.onDestroy;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    public final Function1 getOnDestroy() {
        return this.onDestroy;
    }

    public final KeyguardPreviewRenderer getRenderer() {
        return this.renderer;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Function1 function1;
        KeyguardPreviewRenderer keyguardPreviewRenderer;
        KeyguardPreviewRenderer keyguardPreviewRenderer2;
        if (!this.isDestroyedOrDestroying) {
            KeyguardPreviewRenderer keyguardPreviewRenderer3 = this.renderer;
            if (keyguardPreviewRenderer3 == null || (function1 = this.onDestroy) == null) {
                Log.wtf("KeyguardRemotePreviewManager", "Renderer/onDestroy should not be null.");
                return true;
            }
            int i = message.what;
            if (i == 214) {
                String string = message.getData().getString("initially_selected_slot_id");
                if (string == null) {
                    string = "bottom_start";
                }
                keyguardPreviewRenderer3.onStartCustomizingQuickAffordances(string);
                return true;
            }
            if (i == 707) {
                keyguardPreviewRenderer3.onDefaultPreview();
                return true;
            }
            if (i == 1111) {
                keyguardPreviewRenderer3.hideSmartspace(message.getData().getBoolean("hide_smart_space"));
                return true;
            }
            if (i == 1119) {
                String string2 = message.getData().getString("clock_size");
                if (string2 != null) {
                    ClockSizeSetting clockSizeSetting = string2.equals("clock_size_dynamic") ? ClockSizeSetting.DYNAMIC : string2.equals("clock_size_small") ? ClockSizeSetting.SMALL : null;
                    if (clockSizeSetting != null) {
                        this.repository.getRequestedClockSize().setValue(clockSizeSetting);
                        KeyguardPreviewRenderer keyguardPreviewRenderer4 = this.renderer;
                        if (keyguardPreviewRenderer4 != null) {
                            keyguardPreviewRenderer4.onClockSizeSelected(clockSizeSetting);
                        }
                    }
                }
            } else if (i == 1337) {
                String string3 = message.getData().getString("slot_id");
                if (string3 != null && (keyguardPreviewRenderer = this.renderer) != null) {
                    keyguardPreviewRenderer.onSlotSelected(string3);
                    return true;
                }
            } else {
                if (i != 1988) {
                    function1.invoke(this);
                    return true;
                }
                String string4 = message.getData().getString("slot_id");
                String string5 = message.getData().getString("quick_affordance_id");
                if (string4 != null && string5 != null && (keyguardPreviewRenderer2 = this.renderer) != null) {
                    keyguardPreviewRenderer2.onPreviewQuickAffordanceSelected(string4, string5);
                    return true;
                }
            }
        }
        return true;
    }

    public final Pair<IBinder, Integer> onDestroy() {
        if (!this.isDestroyedOrDestroying) {
            if (Log.isLoggable("KeyguardRemotePreviewManager", 3)) {
                Log.d("KeyguardRemotePreviewManager", "Destroying " + this);
            }
            this.isDestroyedOrDestroying = true;
            KeyguardPreviewRenderer keyguardPreviewRenderer = this.renderer;
            if (keyguardPreviewRenderer != null) {
                this.renderer = null;
                this.onDestroy = null;
                IBinder hostToken = this.repository.getHostToken();
                if (hostToken != null) {
                    hostToken.unlinkToDeath(this, 0);
                }
                CoroutineTracingKt.launchTraced$default(this.scope, null, this.mainDispatcher, null, new PreviewLifecycleObserver$onDestroy$2$1(keyguardPreviewRenderer, null), 5);
                return this.preview.getId();
            }
        }
        return null;
    }

    public final void setOnDestroy(Function1 function1) {
        this.onDestroy = function1;
    }

    public final void setRenderer(KeyguardPreviewRenderer keyguardPreviewRenderer) {
        this.renderer = keyguardPreviewRenderer;
    }
}
