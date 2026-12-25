package com.oplus.systemui.notification.interruption.fullscreenbanner.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class RemoteEditText extends AppCompatEditText {
    public FullScreenBannerHelper mFullScreenBannerHelper;
    public final InputMethodManager mInputMethodManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.view.RemoteEditText$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RemoteEditText this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    RemoteEditText remoteEditText = this.this$0;
                    remoteEditText.mInputMethodManager.viewClicked(remoteEditText);
                    RemoteEditText remoteEditText2 = this.this$0;
                    remoteEditText2.mInputMethodManager.showSoftInput(remoteEditText2, 0);
                    break;
                default:
                    RemoteEditText remoteEditText3 = this.this$0;
                    remoteEditText3.mInputMethodManager.viewClicked(remoteEditText3);
                    RemoteEditText remoteEditText4 = this.this$0;
                    remoteEditText4.mInputMethodManager.showSoftInput(remoteEditText4, 0);
                    break;
            }
        }
    }

    public RemoteEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInputMethodManager = (InputMethodManager) context.getSystemService(InputMethodManager.class);
        requestFocus();
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && this.mInputMethodManager != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            post(anonymousClass1);
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        if (!isFocusable() || !isEnabled()) {
            return true;
        }
        setInnerFocusable(false);
        FullScreenBannerHelper fullScreenBannerHelper = this.mFullScreenBannerHelper;
        if (fullScreenBannerHelper == null) {
            return true;
        }
        fullScreenBannerHelper.closeRemoteInputs();
        fullScreenBannerHelper.mHandler.sendEmptyMessageDelayed(0, 5000L);
        return true;
    }

    public void setFullScreenBannerHelper(FullScreenBannerHelper fullScreenBannerHelper) {
        this.mFullScreenBannerHelper = fullScreenBannerHelper;
    }

    public void setInnerFocusable(boolean z) {
        setFocusableInTouchMode(z);
        setFocusable(z);
        setCursorVisible(z);
        if (z) {
            requestFocus();
        }
    }
}
