package com.android.systemui.keyguard.ui.preview;

import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardRemotePreviewManager {
    public static final Companion Companion = new Companion();
    public static final String KEY_PREVIEW_CALLBACK = "callback";
    public static final String KEY_PREVIEW_SURFACE_PACKAGE = "surface_package";
    public static final String TAG = "KeyguardRemotePreviewManager";
    private final ArrayMap<Pair<IBinder, Integer>, PreviewLifecycleObserver> activePreviews = new ArrayMap<>();
    private final Handler backgroundHandler;
    private final CoroutineDispatcher mainDispatcher;
    private final CoroutineScope mainImmediateScope;
    private final KeyguardPreviewFactory previewFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getKEY_PREVIEW_CALLBACK$annotations() {
        }

        public static /* synthetic */ void getKEY_PREVIEW_SURFACE_PACKAGE$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager$preview$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((KeyguardRemotePreviewManager) this.receiver).destroyObserver((PreviewLifecycleObserver) obj);
            return Unit.INSTANCE;
        }
    }

    public KeyguardRemotePreviewManager(KeyguardPreviewFactory keyguardPreviewFactory, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Handler handler) {
        this.previewFactory = keyguardPreviewFactory;
        this.mainImmediateScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundHandler = handler;
    }

    public final void destroyObserver(PreviewLifecycleObserver previewLifecycleObserver) {
        Pair<IBinder, Integer> pairOnDestroy = previewLifecycleObserver.onDestroy();
        if (pairOnDestroy == null || this.activePreviews.get(pairOnDestroy) != previewLifecycleObserver) {
            return;
        }
        this.activePreviews.remove(pairOnDestroy);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle preview(android.os.Bundle r14) throws android.os.RemoteException {
        /*
            r13 = this;
            java.lang.String r1 = "KeyguardRemotePreviewManager"
            java.lang.String r0 = "Created observer "
            r2 = 0
            if (r14 != 0) goto L9
            goto Lbd
        L9:
            java.lang.String r3 = "KeyguardRemotePreviewManager#previewRepositoryFactory.create"
            kotlinx.coroutines.CoroutineDispatcher r4 = r13.mainDispatcher     // Catch: java.lang.Exception -> Lb0
            com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager$preview$preview$2 r5 = new com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager$preview$preview$2     // Catch: java.lang.Exception -> Lb0
            r5.<init>(r13, r14, r2)     // Catch: java.lang.Exception -> Lb0
            java.lang.Object r14 = com.android.app.tracing.coroutines.CoroutineTracingKt.runBlockingTraced(r3, r4, r5)     // Catch: java.lang.Exception -> Lb0
            com.android.systemui.keyguard.ui.preview.KeyguardPreview r14 = (com.android.systemui.keyguard.ui.preview.KeyguardPreview) r14     // Catch: java.lang.Exception -> Lb0
            com.android.systemui.keyguard.ui.preview.PreviewLifecycleObserver r3 = new com.android.systemui.keyguard.ui.preview.PreviewLifecycleObserver     // Catch: java.lang.Exception -> Lb0
            kotlinx.coroutines.CoroutineScope r4 = r13.mainImmediateScope     // Catch: java.lang.Exception -> Lb0
            kotlinx.coroutines.CoroutineDispatcher r5 = r13.mainDispatcher     // Catch: java.lang.Exception -> Lb0
            com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager$preview$1 r6 = new com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager$preview$1     // Catch: java.lang.Exception -> Lb0
            java.lang.Class<com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager> r9 = com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager.class
            java.lang.String r10 = "destroyObserver"
            java.lang.String r11 = "destroyObserver(Lcom/android/systemui/keyguard/ui/preview/PreviewLifecycleObserver;)V"
            r12 = 0
            r7 = 1
            r8 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> Lab
            r3.<init>(r4, r5, r14, r6)     // Catch: java.lang.Exception -> La7
            r13 = 3
            boolean r13 = android.util.Log.isLoggable(r1, r13)     // Catch: java.lang.Exception -> L46
            if (r13 == 0) goto L49
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L46
            r13.<init>(r0)     // Catch: java.lang.Exception -> L46
            r13.append(r3)     // Catch: java.lang.Exception -> L46
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Exception -> L46
            android.util.Log.d(r1, r13)     // Catch: java.lang.Exception -> L46
            goto L49
        L46:
            r0 = move-exception
            r13 = r0
            goto Lb3
        L49:
            android.util.ArrayMap<kotlin.Pair<android.os.IBinder, java.lang.Integer>, com.android.systemui.keyguard.ui.preview.PreviewLifecycleObserver> r13 = r8.activePreviews     // Catch: java.lang.Exception -> L46
            kotlin.Pair r0 = r14.getId()     // Catch: java.lang.Exception -> L46
            java.lang.Object r13 = r13.get(r0)     // Catch: java.lang.Exception -> L46
            com.android.systemui.keyguard.ui.preview.PreviewLifecycleObserver r13 = (com.android.systemui.keyguard.ui.preview.PreviewLifecycleObserver) r13     // Catch: java.lang.Exception -> L46
            if (r13 == 0) goto L5a
            r8.destroyObserver(r13)     // Catch: java.lang.Exception -> L46
        L5a:
            android.util.ArrayMap<kotlin.Pair<android.os.IBinder, java.lang.Integer>, com.android.systemui.keyguard.ui.preview.PreviewLifecycleObserver> r13 = r8.activePreviews     // Catch: java.lang.Exception -> L46
            kotlin.Pair r0 = r14.getId()     // Catch: java.lang.Exception -> L46
            r13.put(r0, r3)     // Catch: java.lang.Exception -> L46
            com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer r13 = r14.getRenderer()     // Catch: java.lang.Exception -> L46
            r13.render()     // Catch: java.lang.Exception -> L46
            com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository r13 = r14.getRepository()     // Catch: java.lang.Exception -> L46
            android.os.IBinder r13 = r13.getHostToken()     // Catch: java.lang.Exception -> L46
            if (r13 == 0) goto L78
            r0 = 0
            r13.linkToDeath(r3, r0)     // Catch: java.lang.Exception -> L46
        L78:
            android.os.Bundle r13 = new android.os.Bundle     // Catch: java.lang.Exception -> L46
            r13.<init>()     // Catch: java.lang.Exception -> L46
            java.lang.String r0 = "surface_package"
            com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer r14 = r14.getRenderer()     // Catch: java.lang.Exception -> L46
            android.view.SurfaceControlViewHost$SurfacePackage r14 = r14.getSurfacePackage()     // Catch: java.lang.Exception -> L46
            r13.putParcelable(r0, r14)     // Catch: java.lang.Exception -> L46
            android.os.Messenger r14 = new android.os.Messenger     // Catch: java.lang.Exception -> L46
            android.os.Handler r0 = new android.os.Handler     // Catch: java.lang.Exception -> L46
            android.os.Handler r4 = r8.backgroundHandler     // Catch: java.lang.Exception -> L46
            android.os.Looper r4 = r4.getLooper()     // Catch: java.lang.Exception -> L46
            r0.<init>(r4, r3)     // Catch: java.lang.Exception -> L46
            r14.<init>(r0)     // Catch: java.lang.Exception -> L46
            android.os.Message r0 = android.os.Message.obtain()     // Catch: java.lang.Exception -> L46
            r0.replyTo = r14     // Catch: java.lang.Exception -> L46
            java.lang.String r14 = "callback"
            r13.putParcelable(r14, r0)     // Catch: java.lang.Exception -> L46
            return r13
        La7:
            r0 = move-exception
        La8:
            r13 = r0
            r3 = r2
            goto Lb3
        Lab:
            r0 = move-exception
            goto La8
        Lad:
            r0 = move-exception
            r8 = r13
            goto La8
        Lb0:
            r0 = move-exception
            r8 = r13
            goto La8
        Lb3:
            java.lang.String r14 = "Unable to generate preview"
            android.util.Log.e(r1, r14, r13)
            if (r3 == 0) goto Lbd
            r8.destroyObserver(r3)
        Lbd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager.preview(android.os.Bundle):android.os.Bundle");
    }
}
