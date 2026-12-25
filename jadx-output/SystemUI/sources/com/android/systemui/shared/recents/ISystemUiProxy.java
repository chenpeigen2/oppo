package com.android.systemui.shared.recents;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.android.internal.util.ScreenshotRequest;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ISystemUiProxy extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.shared.recents.ISystemUiProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements ISystemUiProxy {
        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void animateNavBarLongPress(boolean z, boolean z2, long j) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void changeBottomGestureAreaRatio(float f) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void changeMistouchBarVisiablity(boolean z, boolean z2) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void expandNotificationPanel() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyAccessibilityButtonClicked(int i) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyAccessibilityButtonLongClicked() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyAppTransition(Bundle bundle) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyInjectAllEvent(MotionEvent motionEvent, MotionEvent motionEvent2, List<MotionEvent> list) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyInjectEvent(MotionEvent motionEvent, MotionEvent motionEvent2) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyKeyEvent(int i) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyPrioritizedRotation(int i) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyRecentsButtonPositionChanged(Rect rect) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifySwipeToRecentFinished() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyTaskbarAutohideSuspend(boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void notifyTaskbarStatus(boolean z, boolean z2) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onAssistantGestureCompletion(float f) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onAssistantProgress(float f) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onBackEvent(KeyEvent keyEvent, int i) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onGetAppIcon(Bitmap bitmap) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onImeSwitcherLongPress() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onImeSwitcherPressed() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onKeyEvent(int i, int i2) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onLauncherUnlockAnimationEnd() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onOverviewHidden(int i) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onOverviewShown(int i) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        @Deprecated
        public void onOverviewShownDeprecated(boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onStatusBarTouchEvent(MotionEvent motionEvent) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void onStatusBarTrackpadEvent(MotionEvent motionEvent) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void setAssistantOverridesRequested(int[] iArr) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void setHomeRotationEnabled(boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void setOverrideHomeButtonLongPress(long j, float f, boolean z) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void startAssistant(Bundle bundle) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void startScreenPinning(int i) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void stopScreenPinning() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void takeScreenshot(ScreenshotRequest screenshotRequest) {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void toggleNotificationPanel() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void toggleQuickSettingsPanel() {
        }

        @Override // com.android.systemui.shared.recents.ISystemUiProxy
        public void updateContextualEduStats(boolean z, String str) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements ISystemUiProxy {
        static final int TRANSACTION_animateNavBarLongPress = 55;
        static final int TRANSACTION_changeBottomGestureAreaRatio = 156;
        static final int TRANSACTION_changeMistouchBarVisiablity = 155;
        static final int TRANSACTION_expandNotificationPanel = 30;
        static final int TRANSACTION_notifyAccessibilityButtonClicked = 16;
        static final int TRANSACTION_notifyAccessibilityButtonLongClicked = 17;
        static final int TRANSACTION_notifyAppTransition = 157;
        static final int TRANSACTION_notifyInjectAllEvent = 152;
        static final int TRANSACTION_notifyInjectEvent = 153;
        static final int TRANSACTION_notifyKeyEvent = 154;
        static final int TRANSACTION_notifyPrioritizedRotation = 26;
        static final int TRANSACTION_notifyRecentsButtonPositionChanged = 60;
        static final int TRANSACTION_notifySwipeToRecentFinished = 158;
        static final int TRANSACTION_notifyTaskbarAutohideSuspend = 49;
        static final int TRANSACTION_notifyTaskbarStatus = 48;
        static final int TRANSACTION_onAssistantGestureCompletion = 19;
        static final int TRANSACTION_onAssistantProgress = 13;
        static final int TRANSACTION_onBackEvent = 45;
        static final int TRANSACTION_onGetAppIcon = 151;
        static final int TRANSACTION_onImeSwitcherLongPress = 58;
        static final int TRANSACTION_onImeSwitcherPressed = 50;
        static final int TRANSACTION_onKeyEvent = 61;
        static final int TRANSACTION_onLauncherUnlockAnimationEnd = 159;
        static final int TRANSACTION_onOverviewHidden = 63;
        static final int TRANSACTION_onOverviewShown = 62;
        static final int TRANSACTION_onOverviewShownDeprecated = 7;
        static final int TRANSACTION_onStatusBarTouchEvent = 10;
        static final int TRANSACTION_onStatusBarTrackpadEvent = 53;
        static final int TRANSACTION_setAssistantOverridesRequested = 54;
        static final int TRANSACTION_setHomeRotationEnabled = 46;
        static final int TRANSACTION_setOverrideHomeButtonLongPress = 56;
        static final int TRANSACTION_startAssistant = 14;
        static final int TRANSACTION_startScreenPinning = 2;
        static final int TRANSACTION_stopScreenPinning = 18;
        static final int TRANSACTION_takeScreenshot = 52;
        static final int TRANSACTION_toggleNotificationPanel = 51;
        static final int TRANSACTION_toggleQuickSettingsPanel = 57;
        static final int TRANSACTION_updateContextualEduStats = 59;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        final class Proxy implements ISystemUiProxy {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void animateNavBarLongPress(boolean z, boolean z2, long j) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(Stub.TRANSACTION_animateNavBarLongPress, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void changeBottomGestureAreaRatio(float f) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    this.mRemote.transact(Stub.TRANSACTION_changeBottomGestureAreaRatio, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void changeMistouchBarVisiablity(boolean z, boolean z2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    this.mRemote.transact(Stub.TRANSACTION_changeMistouchBarVisiablity, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void expandNotificationPanel() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(30, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return ISystemUiProxy.DESCRIPTOR;
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyAccessibilityButtonClicked(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(16, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyAccessibilityButtonLongClicked() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(17, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyAppTransition(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(Stub.TRANSACTION_notifyAppTransition, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyInjectAllEvent(MotionEvent motionEvent, MotionEvent motionEvent2, List<MotionEvent> list) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(motionEvent, 0);
                    parcelObtain.writeTypedObject(motionEvent2, 0);
                    parcelObtain.writeTypedList(list, 0);
                    this.mRemote.transact(Stub.TRANSACTION_notifyInjectAllEvent, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyInjectEvent(MotionEvent motionEvent, MotionEvent motionEvent2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(motionEvent, 0);
                    parcelObtain.writeTypedObject(motionEvent2, 0);
                    this.mRemote.transact(153, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyKeyEvent(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(Stub.TRANSACTION_notifyKeyEvent, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyPrioritizedRotation(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(26, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyRecentsButtonPositionChanged(Rect rect) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(rect, 0);
                    this.mRemote.transact(60, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifySwipeToRecentFinished() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_notifySwipeToRecentFinished, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyTaskbarAutohideSuspend(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(49, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void notifyTaskbarStatus(boolean z, boolean z2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    this.mRemote.transact(48, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onAssistantGestureCompletion(float f) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    this.mRemote.transact(19, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onAssistantProgress(float f) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    this.mRemote.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onBackEvent(KeyEvent keyEvent, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(keyEvent, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(45, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onGetAppIcon(Bitmap bitmap) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bitmap, 0);
                    this.mRemote.transact(Stub.TRANSACTION_onGetAppIcon, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onImeSwitcherLongPress() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_onImeSwitcherLongPress, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onImeSwitcherPressed() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(50, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onKeyEvent(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(Stub.TRANSACTION_onKeyEvent, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onLauncherUnlockAnimationEnd() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_onLauncherUnlockAnimationEnd, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onOverviewHidden(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(63, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onOverviewShown(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(Stub.TRANSACTION_onOverviewShown, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            @Deprecated
            public void onOverviewShownDeprecated(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onStatusBarTouchEvent(MotionEvent motionEvent) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(motionEvent, 0);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void onStatusBarTrackpadEvent(MotionEvent motionEvent) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(motionEvent, 0);
                    this.mRemote.transact(Stub.TRANSACTION_onStatusBarTrackpadEvent, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void setAssistantOverridesRequested(int[] iArr) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeIntArray(iArr);
                    this.mRemote.transact(Stub.TRANSACTION_setAssistantOverridesRequested, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void setHomeRotationEnabled(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(46, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void setOverrideHomeButtonLongPress(long j, float f, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(Stub.TRANSACTION_setOverrideHomeButtonLongPress, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void startAssistant(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void startScreenPinning(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void stopScreenPinning() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(18, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void takeScreenshot(ScreenshotRequest screenshotRequest) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeTypedObject(screenshotRequest, 0);
                    this.mRemote.transact(Stub.TRANSACTION_takeScreenshot, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void toggleNotificationPanel() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_toggleNotificationPanel, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void toggleQuickSettingsPanel() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_toggleQuickSettingsPanel, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.recents.ISystemUiProxy
            public void updateContextualEduStats(boolean z, String str) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISystemUiProxy.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(Stub.TRANSACTION_updateContextualEduStats, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISystemUiProxy.DESCRIPTOR);
        }

        public static ISystemUiProxy asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISystemUiProxy.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISystemUiProxy)) ? new Proxy(iBinder) : (ISystemUiProxy) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISystemUiProxy.DESCRIPTOR);
            }
            if (i == 2) {
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                startScreenPinning(i3);
            } else if (i == 7) {
                boolean z = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                onOverviewShownDeprecated(z);
            } else if (i == 10) {
                MotionEvent motionEvent = (MotionEvent) parcel.readTypedObject(MotionEvent.CREATOR);
                parcel.enforceNoDataAvail();
                onStatusBarTouchEvent(motionEvent);
            } else if (i == 26) {
                int i4 = parcel.readInt();
                parcel.enforceNoDataAvail();
                notifyPrioritizedRotation(i4);
            } else if (i == 30) {
                expandNotificationPanel();
            } else if (i == 13) {
                float f = parcel.readFloat();
                parcel.enforceNoDataAvail();
                onAssistantProgress(f);
            } else if (i == 14) {
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                parcel.enforceNoDataAvail();
                startAssistant(bundle);
            } else if (i == 45) {
                KeyEvent keyEvent = (KeyEvent) parcel.readTypedObject(KeyEvent.CREATOR);
                int i5 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onBackEvent(keyEvent, i5);
            } else if (i != 46) {
                switch (i) {
                    case 16:
                        int i6 = parcel.readInt();
                        parcel.enforceNoDataAvail();
                        notifyAccessibilityButtonClicked(i6);
                        break;
                    case 17:
                        notifyAccessibilityButtonLongClicked();
                        break;
                    case 18:
                        stopScreenPinning();
                        break;
                    case 19:
                        float f2 = parcel.readFloat();
                        parcel.enforceNoDataAvail();
                        onAssistantGestureCompletion(f2);
                        break;
                    default:
                        switch (i) {
                            case 48:
                                boolean z2 = parcel.readBoolean();
                                boolean z3 = parcel.readBoolean();
                                parcel.enforceNoDataAvail();
                                notifyTaskbarStatus(z2, z3);
                                break;
                            case 49:
                                boolean z4 = parcel.readBoolean();
                                parcel.enforceNoDataAvail();
                                notifyTaskbarAutohideSuspend(z4);
                                break;
                            case 50:
                                onImeSwitcherPressed();
                                break;
                            case TRANSACTION_toggleNotificationPanel /* 51 */:
                                toggleNotificationPanel();
                                break;
                            case TRANSACTION_takeScreenshot /* 52 */:
                                ScreenshotRequest screenshotRequest = (ScreenshotRequest) parcel.readTypedObject(ScreenshotRequest.CREATOR);
                                parcel.enforceNoDataAvail();
                                takeScreenshot(screenshotRequest);
                                break;
                            case TRANSACTION_onStatusBarTrackpadEvent /* 53 */:
                                MotionEvent motionEvent2 = (MotionEvent) parcel.readTypedObject(MotionEvent.CREATOR);
                                parcel.enforceNoDataAvail();
                                onStatusBarTrackpadEvent(motionEvent2);
                                break;
                            case TRANSACTION_setAssistantOverridesRequested /* 54 */:
                                int[] iArrCreateIntArray = parcel.createIntArray();
                                parcel.enforceNoDataAvail();
                                setAssistantOverridesRequested(iArrCreateIntArray);
                                break;
                            case TRANSACTION_animateNavBarLongPress /* 55 */:
                                boolean z5 = parcel.readBoolean();
                                boolean z6 = parcel.readBoolean();
                                long j = parcel.readLong();
                                parcel.enforceNoDataAvail();
                                animateNavBarLongPress(z5, z6, j);
                                break;
                            case TRANSACTION_setOverrideHomeButtonLongPress /* 56 */:
                                long j2 = parcel.readLong();
                                float f3 = parcel.readFloat();
                                boolean z7 = parcel.readBoolean();
                                parcel.enforceNoDataAvail();
                                setOverrideHomeButtonLongPress(j2, f3, z7);
                                break;
                            case TRANSACTION_toggleQuickSettingsPanel /* 57 */:
                                toggleQuickSettingsPanel();
                                break;
                            case TRANSACTION_onImeSwitcherLongPress /* 58 */:
                                onImeSwitcherLongPress();
                                break;
                            case TRANSACTION_updateContextualEduStats /* 59 */:
                                boolean z8 = parcel.readBoolean();
                                String string = parcel.readString();
                                parcel.enforceNoDataAvail();
                                updateContextualEduStats(z8, string);
                                break;
                            case 60:
                                Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
                                parcel.enforceNoDataAvail();
                                notifyRecentsButtonPositionChanged(rect);
                                break;
                            case TRANSACTION_onKeyEvent /* 61 */:
                                int i7 = parcel.readInt();
                                int i8 = parcel.readInt();
                                parcel.enforceNoDataAvail();
                                onKeyEvent(i7, i8);
                                break;
                            case TRANSACTION_onOverviewShown /* 62 */:
                                int i9 = parcel.readInt();
                                parcel.enforceNoDataAvail();
                                onOverviewShown(i9);
                                break;
                            case 63:
                                int i10 = parcel.readInt();
                                parcel.enforceNoDataAvail();
                                onOverviewHidden(i10);
                                break;
                            default:
                                switch (i) {
                                    case TRANSACTION_onGetAppIcon /* 151 */:
                                        Bitmap bitmap = (Bitmap) parcel.readTypedObject(Bitmap.CREATOR);
                                        parcel.enforceNoDataAvail();
                                        onGetAppIcon(bitmap);
                                        parcel2.writeNoException();
                                        break;
                                    case TRANSACTION_notifyInjectAllEvent /* 152 */:
                                        Parcelable.Creator creator = MotionEvent.CREATOR;
                                        MotionEvent motionEvent3 = (MotionEvent) parcel.readTypedObject(creator);
                                        MotionEvent motionEvent4 = (MotionEvent) parcel.readTypedObject(creator);
                                        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
                                        parcel.enforceNoDataAvail();
                                        notifyInjectAllEvent(motionEvent3, motionEvent4, arrayListCreateTypedArrayList);
                                        break;
                                    case 153:
                                        Parcelable.Creator creator2 = MotionEvent.CREATOR;
                                        MotionEvent motionEvent5 = (MotionEvent) parcel.readTypedObject(creator2);
                                        MotionEvent motionEvent6 = (MotionEvent) parcel.readTypedObject(creator2);
                                        parcel.enforceNoDataAvail();
                                        notifyInjectEvent(motionEvent5, motionEvent6);
                                        break;
                                    case TRANSACTION_notifyKeyEvent /* 154 */:
                                        int i11 = parcel.readInt();
                                        parcel.enforceNoDataAvail();
                                        notifyKeyEvent(i11);
                                        parcel2.writeNoException();
                                        break;
                                    case TRANSACTION_changeMistouchBarVisiablity /* 155 */:
                                        boolean z9 = parcel.readBoolean();
                                        boolean z10 = parcel.readBoolean();
                                        parcel.enforceNoDataAvail();
                                        changeMistouchBarVisiablity(z9, z10);
                                        break;
                                    case TRANSACTION_changeBottomGestureAreaRatio /* 156 */:
                                        float f4 = parcel.readFloat();
                                        parcel.enforceNoDataAvail();
                                        changeBottomGestureAreaRatio(f4);
                                        break;
                                    case TRANSACTION_notifyAppTransition /* 157 */:
                                        Bundle bundle2 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                                        parcel.enforceNoDataAvail();
                                        notifyAppTransition(bundle2);
                                        break;
                                    case TRANSACTION_notifySwipeToRecentFinished /* 158 */:
                                        notifySwipeToRecentFinished();
                                        break;
                                    case TRANSACTION_onLauncherUnlockAnimationEnd /* 159 */:
                                        onLauncherUnlockAnimationEnd();
                                        break;
                                    default:
                                        return super.onTransact(i, parcel, parcel2, i2);
                                }
                        }
                }
            } else {
                boolean z11 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                setHomeRotationEnabled(z11);
            }
            return true;
        }
    }

    void animateNavBarLongPress(boolean z, boolean z2, long j);

    void changeBottomGestureAreaRatio(float f);

    void changeMistouchBarVisiablity(boolean z, boolean z2);

    void expandNotificationPanel();

    void notifyAccessibilityButtonClicked(int i);

    void notifyAccessibilityButtonLongClicked();

    void notifyAppTransition(Bundle bundle);

    void notifyInjectAllEvent(MotionEvent motionEvent, MotionEvent motionEvent2, List<MotionEvent> list);

    void notifyInjectEvent(MotionEvent motionEvent, MotionEvent motionEvent2);

    void notifyKeyEvent(int i);

    void notifyPrioritizedRotation(int i);

    void notifyRecentsButtonPositionChanged(Rect rect);

    void notifySwipeToRecentFinished();

    void notifyTaskbarAutohideSuspend(boolean z);

    void notifyTaskbarStatus(boolean z, boolean z2);

    void onAssistantGestureCompletion(float f);

    void onAssistantProgress(float f);

    void onBackEvent(KeyEvent keyEvent, int i);

    void onGetAppIcon(Bitmap bitmap);

    void onImeSwitcherLongPress();

    void onImeSwitcherPressed();

    void onKeyEvent(int i, int i2);

    void onLauncherUnlockAnimationEnd();

    void onOverviewHidden(int i);

    void onOverviewShown(int i);

    @Deprecated
    void onOverviewShownDeprecated(boolean z);

    void onStatusBarTouchEvent(MotionEvent motionEvent);

    void onStatusBarTrackpadEvent(MotionEvent motionEvent);

    void setAssistantOverridesRequested(int[] iArr);

    void setHomeRotationEnabled(boolean z);

    void setOverrideHomeButtonLongPress(long j, float f, boolean z);

    void startAssistant(Bundle bundle);

    void startScreenPinning(int i);

    void stopScreenPinning();

    void takeScreenshot(ScreenshotRequest screenshotRequest);

    void toggleNotificationPanel();

    void toggleQuickSettingsPanel();

    void updateContextualEduStats(boolean z, String str);
}
