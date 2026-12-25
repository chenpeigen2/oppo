package com.oplus.keyguard.security.view;

import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OplusKeyguardPinBaseInputView$whiteSwanPinLayoutRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (((OplusKeyguardPinBaseInputView) this.this$0).isAttachedToWindow()) {
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isWhiteSwanFoldDevice()) {
                        OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView = (OplusKeyguardPinBaseInputView) this.this$0;
                        if ((oplusKeyguardPinBaseInputView instanceof OplusKeyguardFixedPinView) || (oplusKeyguardPinBaseInputView instanceof OplusKeyguardPinView)) {
                            boolean zIsOpenOrHalfOpen = DeviceStateController.getInstance().isOpenOrHalfOpen();
                            OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView2 = (OplusKeyguardPinBaseInputView) this.this$0;
                            if (!zIsOpenOrHalfOpen) {
                                OplusKeyguardPinBaseInputView.access$restoreDefaultPinLayout(oplusKeyguardPinBaseInputView2);
                                break;
                            } else {
                                View viewFindViewById = oplusKeyguardPinBaseInputView2.findViewById(R.id.kgd_security_pin_content);
                                if (viewFindViewById != null) {
                                    OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView3 = (OplusKeyguardPinBaseInputView) this.this$0;
                                    viewFindViewById.setPaddingRelative(viewFindViewById.getPaddingStart(), (!(oplusKeyguardPinBaseInputView3 instanceof OplusKeyguardFixedPinView) || (oplusKeyguardPinBaseInputView3 instanceof OplusKeyguardStudyPinView)) ? oplusKeyguardPinBaseInputView3.getResources().getDimensionPixelSize(R.dimen.kgd_security_padding_top_lock_icon_area) : ((OplusKeyguardFixedPinView) oplusKeyguardPinBaseInputView3).getResources().getDimensionPixelSize(R.dimen.kgd_security_padding_top_lock_icon_area_WhiteSwanFolding), viewFindViewById.getPaddingEnd(), ((OplusKeyguardPinBaseInputView) this.this$0).getResources().getDimensionPixelSize(R.dimen.kgd_security_padding_bottom_WhiteSwanFolding));
                                    ((OplusKeyguardPinBaseInputView) this.this$0).setPinMessageAreaMinHeight(R.dimen.keyguard_message_area_height_WhiteSwanFolding);
                                    OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView4 = (OplusKeyguardPinBaseInputView) this.this$0;
                                    oplusKeyguardPinBaseInputView4.setViewTopMargin(R.id.colorSimpleLock, oplusKeyguardPinBaseInputView4.getResources().getDimensionPixelSize(R.dimen.kgd_security_pin_simple_lock_margin_top_WhiteSwanFolding));
                                    OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView5 = (OplusKeyguardPinBaseInputView) this.this$0;
                                    oplusKeyguardPinBaseInputView5.setViewTopMargin(R.id.securityEditInputWidget, oplusKeyguardPinBaseInputView5.getResources().getDimensionPixelSize(R.dimen.kgd_security_numeric_edit_input_widget_margin_top_WhiteSwanFolding));
                                    int i = ((OplusKeyguardPinBaseInputView) this.this$0).getKeyboardWidgetId() == R.id.numericKeygoard ? R.dimen.kgd_security_numeric_keyboard_margin_top_WhiteSwanFolding : R.dimen.kgd_security_pin_dial_keyboard_margin_top_WhiteSwanFolding;
                                    OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView6 = (OplusKeyguardPinBaseInputView) this.this$0;
                                    oplusKeyguardPinBaseInputView6.setViewTopMargin(oplusKeyguardPinBaseInputView6.getKeyboardWidgetId(), ((OplusKeyguardPinBaseInputView) this.this$0).getResources().getDimensionPixelSize(i));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                KgdLogUtil.i(OplusKeyguardAbsKeyInputView.TAG, "playPasswordDialEnterAnim");
                ((COUIPasswordDial) this.this$0).playEnterAnimIfNeeded();
                break;
        }
    }
}
