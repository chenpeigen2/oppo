package com.android.systemui.accessibility;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.android.systemui.R;
import com.android.systemui.accessibility.AccessibilityLogger;
import com.android.systemui.accessibility.MagnificationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MagnificationImpl$4$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MagnificationImpl.AnonymousClass3 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ MagnificationImpl$4$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MagnificationImpl.AnonymousClass3 anonymousClass3 = this.f$0;
                int i = this.f$1;
                boolean z = this.f$2;
                WindowMagnificationController windowMagnificationController = (WindowMagnificationController) anonymousClass3.this$0.mWindowMagnificationControllerSupplier.get(i);
                if (windowMagnificationController != null) {
                    windowMagnificationController.setMagnifyKeyboard(z);
                    break;
                }
                break;
            case 1:
                MagnificationImpl.AnonymousClass3 anonymousClass32 = this.f$0;
                int i2 = this.f$1;
                boolean z2 = this.f$2;
                WindowMagnificationController windowMagnificationController2 = (WindowMagnificationController) anonymousClass32.this$0.mWindowMagnificationControllerSupplier.get(i2);
                if (windowMagnificationController2 != null) {
                    windowMagnificationController2.setMagnifyTyping(z2);
                    break;
                }
                break;
            case 2:
                MagnificationImpl.AnonymousClass3 anonymousClass33 = this.f$0;
                int i3 = this.f$1;
                boolean z3 = this.f$2;
                MagnificationImpl magnificationImpl = anonymousClass33.this$0;
                WindowMagnificationController windowMagnificationController3 = (WindowMagnificationController) magnificationImpl.mWindowMagnificationControllerSupplier.get(i3);
                if (windowMagnificationController3 != null) {
                    windowMagnificationController3.mSettingsPanelVisibility = z3;
                    if (windowMagnificationController3.isActivated()) {
                        windowMagnificationController3.mDragView.setBackground(windowMagnificationController3.mContext.getResources().getDrawable(z3 ? R.drawable.accessibility_window_magnification_drag_handle_background_change_inset : R.drawable.accessibility_window_magnification_drag_handle_background_inset));
                        windowMagnificationController3.mDragView.setColorFilter(new PorterDuffColorFilter(windowMagnificationController3.mContext.getColor(z3 ? R.color.magnification_border_color : R.color.magnification_drag_handle_stroke), PorterDuff.Mode.SRC_ATOP));
                    }
                    AccessibilityLogger accessibilityLogger = magnificationImpl.mA11yLogger;
                    if (!z3) {
                        accessibilityLogger.log(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_CLOSED);
                        break;
                    } else {
                        accessibilityLogger.logWithPosition(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_PANEL_OPENED, windowMagnificationController3.isActivated() ? 2 : 1);
                        break;
                    }
                }
                break;
            case 3:
                MagnificationImpl.AnonymousClass3 anonymousClass34 = this.f$0;
                int i4 = this.f$1;
                boolean z4 = this.f$2;
                WindowMagnificationController windowMagnificationController4 = (WindowMagnificationController) anonymousClass34.this$0.mWindowMagnificationControllerSupplier.get(i4);
                if (windowMagnificationController4 != null && windowMagnificationController4.isActivated()) {
                    windowMagnificationController4.setEditMagnifierSizeMode(z4);
                    break;
                }
                break;
            default:
                MagnificationImpl.AnonymousClass3 anonymousClass35 = this.f$0;
                int i5 = this.f$1;
                boolean z5 = this.f$2;
                WindowMagnificationController windowMagnificationController5 = (WindowMagnificationController) anonymousClass35.this$0.mWindowMagnificationControllerSupplier.get(i5);
                if (windowMagnificationController5 != null) {
                    windowMagnificationController5.setDiagonalScrolling(z5);
                    break;
                }
                break;
        }
    }
}
