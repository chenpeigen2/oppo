package com.android.systemui.shared.recents;

import android.app.contextualsearch.ContextualSearchConfig;
import android.graphics.Region;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ILauncherProxy extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.shared.recents.ILauncherProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements ILauncherProxy {
        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void appTransitionPending(boolean z) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void checkNavBarModes(int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void disable(int i, int i2, int i3, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void enterStageSplitFromRunningApp(int i, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void finishBarAnimations(int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void getPreAppIcon() {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void iconPaperZoomOut(float f) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void invokeContextualSearch(int i, ContextualSearchConfig contextualSearchConfig) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void notifyCapsuleChange(Bundle bundle) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void notifyHomeHandleTriggerLongPress() {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onActionCornerActivated(int i, int i2) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onActiveNavBarRegionChanges(Region region) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onAssistantAvailable(boolean z, boolean z2) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onAssistantOverrideInvoked(int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onAssistantVisibilityChanged(float f) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onCommand(Bundle bundle) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onDisplayAddSystemDecorations(int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onDisplayRemoveSystemDecorations(int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onDisplayRemoved(int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onInitialize(Bundle bundle) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onNavButtonsDarkIntensityChanged(float f) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onNavbarInitialize() {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onNavigationBarLumaSamplingEnabled(int i, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onOplusSystemBarAttributesChanged(int i, int i2, int i3, String str) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onOverviewHidden(boolean z, boolean z2) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onOverviewShown(boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onOverviewToggle() {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onRotationProposal(int i, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onSystemBarAttributesChanged(int i, int i2) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onSystemUiStateChanged(long j, int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onTaskbarToggled() {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onTransitionModeUpdated(int i, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void onUnbind(IRemoteCallback iRemoteCallback) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void startCircleToSearchOnRecentsAnimRealFinish(IRemoteCallback iRemoteCallback) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void switchPreApp(int i) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void switchPreAppCurvedGesture() {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void touchAutoDim(int i, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void transitionTo(int i, int i2, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ILauncherProxy
        public void updateWallpaperVisibility(int i, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ILauncherProxy {
        static final int TRANSACTION_appTransitionPending = 35;
        static final int TRANSACTION_checkNavBarModes = 31;
        static final int TRANSACTION_disable = 20;
        static final int TRANSACTION_enterStageSplitFromRunningApp = 26;
        static final int TRANSACTION_finishBarAnimations = 32;
        static final int TRANSACTION_getPreAppIcon = 151;
        static final int TRANSACTION_iconPaperZoomOut = 154;
        static final int TRANSACTION_invokeContextualSearch = 41;
        static final int TRANSACTION_notifyCapsuleChange = 156;
        static final int TRANSACTION_notifyHomeHandleTriggerLongPress = 158;
        static final int TRANSACTION_onActionCornerActivated = 40;
        static final int TRANSACTION_onActiveNavBarRegionChanges = 12;
        static final int TRANSACTION_onAssistantAvailable = 14;
        static final int TRANSACTION_onAssistantOverrideInvoked = 29;
        static final int TRANSACTION_onAssistantVisibilityChanged = 15;
        static final int TRANSACTION_onCommand = 160;
        static final int TRANSACTION_onDisplayAddSystemDecorations = 37;
        static final int TRANSACTION_onDisplayRemoveSystemDecorations = 39;
        static final int TRANSACTION_onDisplayRemoved = 38;
        static final int TRANSACTION_onInitialize = 13;
        static final int TRANSACTION_onNavButtonsDarkIntensityChanged = 23;
        static final int TRANSACTION_onNavbarInitialize = 157;
        static final int TRANSACTION_onNavigationBarLumaSamplingEnabled = 24;
        static final int TRANSACTION_onOplusSystemBarAttributesChanged = 155;
        static final int TRANSACTION_onOverviewHidden = 9;
        static final int TRANSACTION_onOverviewShown = 8;
        static final int TRANSACTION_onOverviewToggle = 7;
        static final int TRANSACTION_onRotationProposal = 19;
        static final int TRANSACTION_onSystemBarAttributesChanged = 21;
        static final int TRANSACTION_onSystemUiStateChanged = 17;
        static final int TRANSACTION_onTaskbarToggled = 28;
        static final int TRANSACTION_onTransitionModeUpdated = 22;
        static final int TRANSACTION_onUnbind = 36;
        static final int TRANSACTION_startCircleToSearchOnRecentsAnimRealFinish = 159;
        static final int TRANSACTION_switchPreApp = 152;
        static final int TRANSACTION_switchPreAppCurvedGesture = 153;
        static final int TRANSACTION_touchAutoDim = 33;
        static final int TRANSACTION_transitionTo = 34;
        static final int TRANSACTION_updateWallpaperVisibility = 30;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes.dex */
        final class Proxy implements ILauncherProxy {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void appTransitionPending(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(35, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void checkNavBarModes(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(31, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void disable(int i, int i2, int i3, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(20, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void enterStageSplitFromRunningApp(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(26, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void finishBarAnimations(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(32, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return ILauncherProxy.DESCRIPTOR;
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void getPreAppIcon() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getPreAppIcon, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void iconPaperZoomOut(float f) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    this.mRemote.transact(Stub.TRANSACTION_iconPaperZoomOut, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void invokeContextualSearch(int i, ContextualSearchConfig contextualSearchConfig) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(contextualSearchConfig, 0);
                    this.mRemote.transact(41, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void notifyCapsuleChange(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(Stub.TRANSACTION_notifyCapsuleChange, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void notifyHomeHandleTriggerLongPress() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_notifyHomeHandleTriggerLongPress, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onActionCornerActivated(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(40, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onActiveNavBarRegionChanges(Region region) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(region, 0);
                    this.mRemote.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onAssistantAvailable(boolean z, boolean z2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    this.mRemote.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onAssistantOverrideInvoked(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(29, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onAssistantVisibilityChanged(float f) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    this.mRemote.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onCommand(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(Stub.TRANSACTION_onCommand, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onDisplayAddSystemDecorations(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(37, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onDisplayRemoveSystemDecorations(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(39, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onDisplayRemoved(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(38, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onInitialize(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onNavButtonsDarkIntensityChanged(float f) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    this.mRemote.transact(23, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onNavbarInitialize() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_onNavbarInitialize, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onNavigationBarLumaSamplingEnabled(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(24, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onOplusSystemBarAttributesChanged(int i, int i2, int i3, String str) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_onOplusSystemBarAttributesChanged, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onOverviewHidden(boolean z, boolean z2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onOverviewShown(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onOverviewToggle() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onRotationProposal(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(19, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onSystemBarAttributesChanged(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(21, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onSystemUiStateChanged(long j, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onTaskbarToggled() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    this.mRemote.transact(28, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onTransitionModeUpdated(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(22, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void onUnbind(IRemoteCallback iRemoteCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iRemoteCallback);
                    this.mRemote.transact(36, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void startCircleToSearchOnRecentsAnimRealFinish(IRemoteCallback iRemoteCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iRemoteCallback);
                    this.mRemote.transact(Stub.TRANSACTION_startCircleToSearchOnRecentsAnimRealFinish, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void switchPreApp(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(Stub.TRANSACTION_switchPreApp, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void switchPreAppCurvedGesture() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    this.mRemote.transact(153, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void touchAutoDim(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(33, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void transitionTo(int i, int i2, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(34, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ILauncherProxy
            public void updateWallpaperVisibility(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(30, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ILauncherProxy.DESCRIPTOR);
        }

        public static ILauncherProxy asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ILauncherProxy.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILauncherProxy)) ? new Proxy(iBinder) : (ILauncherProxy) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ILauncherProxy.DESCRIPTOR);
            }
            if (i == 7) {
                onOverviewToggle();
            } else if (i == 8) {
                boolean z = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                onOverviewShown(z);
            } else if (i == 9) {
                boolean z2 = parcel.readBoolean();
                boolean z3 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                onOverviewHidden(z2, z3);
            } else if (i == 17) {
                long j = parcel.readLong();
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onSystemUiStateChanged(j, i3);
            } else if (i != 26) {
                switch (i) {
                    case 12:
                        Region region = (Region) parcel.readTypedObject(Region.CREATOR);
                        parcel.enforceNoDataAvail();
                        onActiveNavBarRegionChanges(region);
                        break;
                    case 13:
                        Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                        parcel.enforceNoDataAvail();
                        onInitialize(bundle);
                        break;
                    case 14:
                        boolean z4 = parcel.readBoolean();
                        boolean z5 = parcel.readBoolean();
                        parcel.enforceNoDataAvail();
                        onAssistantAvailable(z4, z5);
                        break;
                    case 15:
                        float f = parcel.readFloat();
                        parcel.enforceNoDataAvail();
                        onAssistantVisibilityChanged(f);
                        break;
                    default:
                        switch (i) {
                            case 19:
                                int i4 = parcel.readInt();
                                boolean z6 = parcel.readBoolean();
                                parcel.enforceNoDataAvail();
                                onRotationProposal(i4, z6);
                                break;
                            case 20:
                                int i5 = parcel.readInt();
                                int i6 = parcel.readInt();
                                int i7 = parcel.readInt();
                                boolean z7 = parcel.readBoolean();
                                parcel.enforceNoDataAvail();
                                disable(i5, i6, i7, z7);
                                break;
                            case 21:
                                int i8 = parcel.readInt();
                                int i9 = parcel.readInt();
                                parcel.enforceNoDataAvail();
                                onSystemBarAttributesChanged(i8, i9);
                                break;
                            case 22:
                                int i10 = parcel.readInt();
                                boolean z8 = parcel.readBoolean();
                                parcel.enforceNoDataAvail();
                                onTransitionModeUpdated(i10, z8);
                                break;
                            case 23:
                                float f2 = parcel.readFloat();
                                parcel.enforceNoDataAvail();
                                onNavButtonsDarkIntensityChanged(f2);
                                break;
                            case 24:
                                int i11 = parcel.readInt();
                                boolean z9 = parcel.readBoolean();
                                parcel.enforceNoDataAvail();
                                onNavigationBarLumaSamplingEnabled(i11, z9);
                                break;
                            default:
                                switch (i) {
                                    case 28:
                                        onTaskbarToggled();
                                        break;
                                    case 29:
                                        int i12 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        onAssistantOverrideInvoked(i12);
                                        break;
                                    case 30:
                                        int i13 = parcel.readInt();
                                        boolean z10 = parcel.readBoolean();
                                        parcel.enforceNoDataAvail();
                                        updateWallpaperVisibility(i13, z10);
                                        break;
                                    case 31:
                                        int i14 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        checkNavBarModes(i14);
                                        break;
                                    case 32:
                                        int i15 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        finishBarAnimations(i15);
                                        break;
                                    case 33:
                                        int i16 = parcel.readInt();
                                        boolean z11 = parcel.readBoolean();
                                        parcel.enforceNoDataAvail();
                                        touchAutoDim(i16, z11);
                                        break;
                                    case 34:
                                        int i17 = parcel.readInt();
                                        int i18 = parcel.readInt();
                                        boolean z12 = parcel.readBoolean();
                                        parcel.enforceNoDataAvail();
                                        transitionTo(i17, i18, z12);
                                        break;
                                    case 35:
                                        boolean z13 = parcel.readBoolean();
                                        parcel.enforceNoDataAvail();
                                        appTransitionPending(z13);
                                        break;
                                    case 36:
                                        IRemoteCallback iRemoteCallbackAsInterface = IRemoteCallback.Stub.asInterface(parcel.readStrongBinder());
                                        parcel.enforceNoDataAvail();
                                        onUnbind(iRemoteCallbackAsInterface);
                                        break;
                                    case 37:
                                        int i19 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        onDisplayAddSystemDecorations(i19);
                                        break;
                                    case 38:
                                        int i20 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        onDisplayRemoved(i20);
                                        break;
                                    case 39:
                                        int i21 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        onDisplayRemoveSystemDecorations(i21);
                                        break;
                                    case 40:
                                        int i22 = parcel.readInt();
                                        int i23 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        onActionCornerActivated(i22, i23);
                                        break;
                                    case 41:
                                        int i24 = parcel.readInt();
                                        ContextualSearchConfig contextualSearchConfig = (ContextualSearchConfig) parcel.readTypedObject(ContextualSearchConfig.CREATOR);
                                        parcel.enforceNoDataAvail();
                                        invokeContextualSearch(i24, contextualSearchConfig);
                                        break;
                                    default:
                                        switch (i) {
                                            case TRANSACTION_getPreAppIcon /* 151 */:
                                                getPreAppIcon();
                                                break;
                                            case TRANSACTION_switchPreApp /* 152 */:
                                                int i25 = parcel.readInt();
                                                parcel.enforceNoDataAvail();
                                                switchPreApp(i25);
                                                break;
                                            case 153:
                                                switchPreAppCurvedGesture();
                                                break;
                                            case TRANSACTION_iconPaperZoomOut /* 154 */:
                                                float f3 = parcel.readFloat();
                                                parcel.enforceNoDataAvail();
                                                iconPaperZoomOut(f3);
                                                break;
                                            case TRANSACTION_onOplusSystemBarAttributesChanged /* 155 */:
                                                int i26 = parcel.readInt();
                                                int i27 = parcel.readInt();
                                                int i28 = parcel.readInt();
                                                String string = parcel.readString();
                                                parcel.enforceNoDataAvail();
                                                onOplusSystemBarAttributesChanged(i26, i27, i28, string);
                                                break;
                                            case TRANSACTION_notifyCapsuleChange /* 156 */:
                                                Bundle bundle2 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                                                parcel.enforceNoDataAvail();
                                                notifyCapsuleChange(bundle2);
                                                break;
                                            case TRANSACTION_onNavbarInitialize /* 157 */:
                                                onNavbarInitialize();
                                                break;
                                            case TRANSACTION_notifyHomeHandleTriggerLongPress /* 158 */:
                                                notifyHomeHandleTriggerLongPress();
                                                break;
                                            case TRANSACTION_startCircleToSearchOnRecentsAnimRealFinish /* 159 */:
                                                IRemoteCallback iRemoteCallbackAsInterface2 = IRemoteCallback.Stub.asInterface(parcel.readStrongBinder());
                                                parcel.enforceNoDataAvail();
                                                startCircleToSearchOnRecentsAnimRealFinish(iRemoteCallbackAsInterface2);
                                                break;
                                            case TRANSACTION_onCommand /* 160 */:
                                                Bundle bundle3 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                                                parcel.enforceNoDataAvail();
                                                onCommand(bundle3);
                                                break;
                                            default:
                                                return super.onTransact(i, parcel, parcel2, i2);
                                        }
                                }
                        }
                }
            } else {
                int i29 = parcel.readInt();
                boolean z14 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                enterStageSplitFromRunningApp(i29, z14);
            }
            return true;
        }
    }

    void appTransitionPending(boolean z);

    void checkNavBarModes(int i);

    void disable(int i, int i2, int i3, boolean z);

    void enterStageSplitFromRunningApp(int i, boolean z);

    void finishBarAnimations(int i);

    void getPreAppIcon();

    void iconPaperZoomOut(float f);

    void invokeContextualSearch(int i, ContextualSearchConfig contextualSearchConfig);

    void notifyCapsuleChange(Bundle bundle);

    void notifyHomeHandleTriggerLongPress();

    void onActionCornerActivated(int i, int i2);

    void onActiveNavBarRegionChanges(Region region);

    void onAssistantAvailable(boolean z, boolean z2);

    void onAssistantOverrideInvoked(int i);

    void onAssistantVisibilityChanged(float f);

    void onCommand(Bundle bundle);

    void onDisplayAddSystemDecorations(int i);

    void onDisplayRemoveSystemDecorations(int i);

    void onDisplayRemoved(int i);

    void onInitialize(Bundle bundle);

    void onNavButtonsDarkIntensityChanged(float f);

    void onNavbarInitialize();

    void onNavigationBarLumaSamplingEnabled(int i, boolean z);

    void onOplusSystemBarAttributesChanged(int i, int i2, int i3, String str);

    void onOverviewHidden(boolean z, boolean z2);

    void onOverviewShown(boolean z);

    void onOverviewToggle();

    void onRotationProposal(int i, boolean z);

    void onSystemBarAttributesChanged(int i, int i2);

    void onSystemUiStateChanged(long j, int i);

    void onTaskbarToggled();

    void onTransitionModeUpdated(int i, boolean z);

    void onUnbind(IRemoteCallback iRemoteCallback);

    void startCircleToSearchOnRecentsAnimRealFinish(IRemoteCallback iRemoteCallback);

    void switchPreApp(int i);

    void switchPreAppCurvedGesture();

    void touchAutoDim(int i, boolean z);

    void transitionTo(int i, int i2, boolean z);

    void updateWallpaperVisibility(int i, boolean z);
}
