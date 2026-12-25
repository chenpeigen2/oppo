package com.android.wm.shell.shared.compat;

import android.annotation.Nullable;
import android.os.Binder;
import android.os.IBinder;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.systemui.keyguard.KeyguardViewMediator$10$$ExternalSyntheticLambda5;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SurfaceTransition {
    private final Mode mMode;

    @Nullable
    private final IRemoteAnimationRunner mRunner;

    @Nullable
    private final IRemoteTransition mTransition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum Mode {
        LEGACY,
        SHELL
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    class ParamsLegacy extends Params {

        @Nullable
        public final RemoteAnimationTarget[] appsCompat;

        @Nullable
        public final IRemoteAnimationFinishedCallback finishedCallbackCompat;

        @Nullable
        private AnimatedSurface[] mApps;

        @Nullable
        private AnimatedSurface[] mNonApps;

        @Nullable
        private AnimatedSurface[] mWallpapers;

        @Nullable
        public final RemoteAnimationTarget[] nonAppsCompat;
        public final int transit;

        @Nullable
        public final RemoteAnimationTarget[] wallpapersCompat;

        public ParamsLegacy(long j, long j2, int i, @Nullable RemoteAnimationTarget[] remoteAnimationTargetArr, @Nullable RemoteAnimationTarget[] remoteAnimationTargetArr2, @Nullable RemoteAnimationTarget[] remoteAnimationTargetArr3, @Nullable IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            super(j, j2);
            this.transit = i;
            this.appsCompat = remoteAnimationTargetArr;
            this.wallpapersCompat = remoteAnimationTargetArr2;
            this.nonAppsCompat = remoteAnimationTargetArr3;
            this.finishedCallbackCompat = iRemoteAnimationFinishedCallback;
            if (remoteAnimationTargetArr != null) {
                this.mApps = (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0(1));
            }
            if (remoteAnimationTargetArr2 != null) {
                this.mWallpapers = (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr2).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0(2));
            }
            if (remoteAnimationTargetArr3 != null) {
                this.mNonApps = (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr3).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0(3));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$new$0(int i) {
            return new AnimatedSurface[i];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$new$1(int i) {
            return new AnimatedSurface[i];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$new$2(int i) {
            return new AnimatedSurface[i];
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        public Params copyWith(final ThrowingCallback throwingCallback) {
            return new ParamsLegacy(this.startTime, this.fadeoutDuration, this.transit, this.appsCompat, this.wallpapersCompat, this.nonAppsCompat, new IRemoteAnimationFinishedCallback() { // from class: com.android.wm.shell.shared.compat.SurfaceTransition.ParamsLegacy.1
                public IBinder asBinder() {
                    IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = ParamsLegacy.this.finishedCallbackCompat;
                    return iRemoteAnimationFinishedCallback != null ? iRemoteAnimationFinishedCallback.asBinder() : new Binder();
                }

                public void onAnimationFinished() {
                    throwingCallback.invoke(null);
                }
            });
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public AnimatedSurface[] getApps() {
            return this.mApps;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public AnimatedSurface[] getNonApps() {
            return this.mNonApps;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public SurfaceControl.Transaction getStartTransaction() {
            return null;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public AnimatedSurface[] getWallpapers() {
            return this.mWallpapers;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        public boolean hasFinishedCallback() {
            return this.finishedCallbackCompat != null;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        public void invokeCallback(@Nullable SurfaceControl.Transaction transaction) {
            IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.finishedCallbackCompat;
            if (iRemoteAnimationFinishedCallback == null) {
                return;
            }
            iRemoteAnimationFinishedCallback.onAnimationFinished();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class ParamsShell extends Params {

        @Nullable
        public final IRemoteTransitionFinishedCallback finishedCallbackShell;

        @Nullable
        public final TransitionInfo info;

        @Nullable
        private AnimatedSurface[] mApps;

        @Nullable
        private AnimatedSurface[] mNonApps;

        @Nullable
        private AnimatedSurface[] mWallpapers;

        @Nullable
        public final IBinder token;

        @Nullable
        public final SurfaceControl.Transaction transaction;

        public ParamsShell(long j, long j2, @Nullable IBinder iBinder, @Nullable TransitionInfo transitionInfo, @Nullable SurfaceControl.Transaction transaction, @Nullable IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            super(j, j2);
            this.token = iBinder;
            this.info = transitionInfo;
            this.transaction = transaction;
            this.finishedCallbackShell = iRemoteTransitionFinishedCallback;
            if (transitionInfo != null) {
                TransitionUtil.LeafTaskFilter leafTaskFilter = new TransitionUtil.LeafTaskFilter(transitionInfo);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = transitionInfo.getChanges().size();
                int i = 0;
                for (int i2 = 0; i2 < transitionInfo.getChanges().size(); i2++) {
                    TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i2);
                    if (leafTaskFilter.test(change)) {
                        arrayList.add(AnimatedSurfaceUtils.from(change, size - i2));
                    }
                    if (TransitionUtil.isWallpaper(change)) {
                        arrayList2.add(AnimatedSurfaceUtils.from(change, size - i2));
                    }
                    if (TransitionUtil.isNonApp(change)) {
                        arrayList3.add(AnimatedSurfaceUtils.from(change, size - i2));
                    }
                }
                this.mApps = (AnimatedSurface[]) arrayList.toArray(new SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0(i));
                this.mWallpapers = (AnimatedSurface[]) arrayList2.toArray(new SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0(4));
                this.mNonApps = (AnimatedSurface[]) arrayList3.toArray(new SurfaceTransition$ParamsShell$$ExternalSyntheticLambda0(5));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$new$0(int i) {
            return new AnimatedSurface[i];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$new$1(int i) {
            return new AnimatedSurface[i];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$new$2(int i) {
            return new AnimatedSurface[i];
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        public Params copyWith(final ThrowingCallback throwingCallback) {
            return new ParamsShell(this.startTime, this.fadeoutDuration, this.token, this.info, this.transaction, new IRemoteTransitionFinishedCallback() { // from class: com.android.wm.shell.shared.compat.SurfaceTransition.ParamsShell.1
                public IBinder asBinder() {
                    IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = ParamsShell.this.finishedCallbackShell;
                    return iRemoteTransitionFinishedCallback != null ? iRemoteTransitionFinishedCallback.asBinder() : new Binder();
                }

                public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
                    throwingCallback.invoke(transaction);
                }
            });
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public AnimatedSurface[] getApps() {
            return this.mApps;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public AnimatedSurface[] getNonApps() {
            return this.mNonApps;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public SurfaceControl.Transaction getStartTransaction() {
            return this.transaction;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        @Nullable
        public AnimatedSurface[] getWallpapers() {
            return this.mWallpapers;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        public boolean hasFinishedCallback() {
            return this.finishedCallbackShell != null;
        }

        @Override // com.android.wm.shell.shared.compat.SurfaceTransition.Params
        public void invokeCallback(@Nullable SurfaceControl.Transaction transaction) {
            IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.finishedCallbackShell;
            if (iRemoteTransitionFinishedCallback == null) {
                return;
            }
            iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @FunctionalInterface
    public interface ThrowingCallback {
        void invoke(@Nullable SurfaceControl.Transaction transaction);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
    
        if (r5 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        r2.mMode = r3;
        r2.mRunner = r4;
        r2.mTransition = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        if (r5 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private SurfaceTransition(com.android.wm.shell.shared.compat.SurfaceTransition.Mode r3, @android.annotation.Nullable android.view.IRemoteAnimationRunner r4, @android.annotation.Nullable android.window.IRemoteTransition r5) {
        /*
            r2 = this;
            r2.<init>()
            int r0 = r3.ordinal()
            if (r0 == 0) goto L18
            r1 = 1
            if (r0 != r1) goto L11
            if (r4 != 0) goto L23
            if (r5 == 0) goto L23
            goto L1c
        L11:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r3 = 0
            r2.<init>(r3, r3)
            throw r2
        L18:
            if (r4 == 0) goto L23
            if (r5 != 0) goto L23
        L1c:
            r2.mMode = r3
            r2.mRunner = r4
            r2.mTransition = r5
            return
        L23:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.name()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid configuration for "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ": transition="
            r0.append(r3)
            r0.append(r5)
            java.lang.String r3 = " runner="
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.shared.compat.SurfaceTransition.<init>(com.android.wm.shell.shared.compat.SurfaceTransition$Mode, android.view.IRemoteAnimationRunner, android.window.IRemoteTransition):void");
    }

    public static SurfaceTransition from(IRemoteAnimationRunner iRemoteAnimationRunner) {
        return new SurfaceTransition(Mode.LEGACY, iRemoteAnimationRunner, null);
    }

    public void startAnimation(Params params) {
        int iOrdinal = this.mMode.ordinal();
        if (iOrdinal == 0) {
            if (!(params instanceof ParamsLegacy)) {
                Path$$ExternalSyntheticBUOutline0.m("SurfaceTransition in compat mode with Shell params");
                return;
            }
            ParamsLegacy paramsLegacy = (ParamsLegacy) params;
            IRemoteAnimationRunner iRemoteAnimationRunner = this.mRunner;
            if (iRemoteAnimationRunner != null) {
                iRemoteAnimationRunner.onAnimationStart(paramsLegacy.transit, paramsLegacy.appsCompat, paramsLegacy.wallpapersCompat, paramsLegacy.nonAppsCompat, paramsLegacy.finishedCallbackCompat);
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        if (!(params instanceof ParamsShell)) {
            Path$$ExternalSyntheticBUOutline0.m("SurfaceTransition in Shell mode with compat params");
            return;
        }
        ParamsShell paramsShell = (ParamsShell) params;
        IRemoteTransition iRemoteTransition = this.mTransition;
        if (iRemoteTransition != null) {
            iRemoteTransition.startAnimation(paramsShell.token, paramsShell.info, paramsShell.transaction, paramsShell.finishedCallbackShell);
        }
    }

    public static SurfaceTransition from(IRemoteTransition iRemoteTransition) {
        return new SurfaceTransition(Mode.SHELL, null, iRemoteTransition);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class Params {
        public final long fadeoutDuration;
        public final long startTime;

        public Params(long j, long j2) {
            this.startTime = j;
            this.fadeoutDuration = j2;
        }

        public static Params create(long j, long j2, int i, @Nullable RemoteAnimationTarget[] remoteAnimationTargetArr, @Nullable RemoteAnimationTarget[] remoteAnimationTargetArr2, @Nullable RemoteAnimationTarget[] remoteAnimationTargetArr3, @Nullable IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            return new ParamsLegacy(j, j2, i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
        }

        public abstract Params copyWith(ThrowingCallback throwingCallback);

        @Nullable
        public abstract AnimatedSurface[] getApps();

        @Nullable
        public abstract AnimatedSurface[] getNonApps();

        @Nullable
        public abstract SurfaceControl.Transaction getStartTransaction();

        @Nullable
        public abstract AnimatedSurface[] getWallpapers();

        public abstract boolean hasFinishedCallback();

        public void invokeCallback() {
            invokeCallback(null);
        }

        public abstract void invokeCallback(@Nullable SurfaceControl.Transaction transaction);

        public static Params create(long j, long j2, @Nullable IBinder iBinder, @Nullable TransitionInfo transitionInfo, @Nullable SurfaceControl.Transaction transaction, @Nullable IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            return new ParamsShell(j, j2, iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
        }
    }
}
