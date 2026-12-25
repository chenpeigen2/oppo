package com.oplus.systemui.subdisplay.security.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.TextKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.edittext.COUIEditText;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubEditInputWidget extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubEditInputWidget";
    public ImageView kgdSecurityNumericOk;
    private InputConnection mInputConnection;
    private final Integer[] mNumKeyEvents;
    public COUIEditText securityEditText;
    private final Lazy shakeAnimator$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.widget.SubEditInputWidget$setPasswordEntryEnabled$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ SubEditInputWidget this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.isShown()) {
                COUIEditText cOUIEditText = this.this$0.securityEditText;
                if (cOUIEditText == null) {
                    cOUIEditText = null;
                }
                if (cOUIEditText.isEnabled()) {
                    COUIEditText cOUIEditText2 = this.this$0.securityEditText;
                    if (cOUIEditText2 == null) {
                        cOUIEditText2 = null;
                    }
                    cOUIEditText2.requestFocus();
                    COUIEditText cOUIEditText3 = this.this$0.securityEditText;
                    (cOUIEditText3 != null ? cOUIEditText3 : null).findFocus();
                }
            }
        }
    }

    public SubEditInputWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mNumKeyEvents = new Integer[]{7, 8, 9, 10, 11, 12, 13, 14, 15, 16};
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        SubEditInputWidget$$ExternalSyntheticLambda0 subEditInputWidget$$ExternalSyntheticLambda0 = new SubEditInputWidget$$ExternalSyntheticLambda0();
        subEditInputWidget$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shakeAnimator$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) subEditInputWidget$$ExternalSyntheticLambda0);
    }

    private final ObjectAnimator getShakeAnimator() {
        return (ObjectAnimator) this.shakeAnimator$delegate.getValue();
    }

    public final void addTextChangedListener(TextWatcher textWatcher) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        cOUIEditText.addTextChangedListener(textWatcher);
    }

    public final void appendOrInsert(String str) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        int selectionStart = cOUIEditText.getSelectionStart();
        COUIEditText cOUIEditText2 = this.securityEditText;
        if (cOUIEditText2 == null) {
            cOUIEditText2 = null;
        }
        Editable editableText = cOUIEditText2.getEditableText();
        if (editableText != null && editableText.length() != 0 && selectionStart != editableText.length()) {
            editableText.insert(selectionStart, str);
        } else {
            COUIEditText cOUIEditText3 = this.securityEditText;
            (cOUIEditText3 != null ? cOUIEditText3 : null).append(str);
        }
    }

    public final CharSequence getEntry() {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        return cOUIEditText.getText();
    }

    public final int getInputFilterLength$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
        return 0;
    }

    public final void inputRequestFocus() {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        cOUIEditText.requestFocus();
        COUIEditText cOUIEditText2 = this.securityEditText;
        (cOUIEditText2 != null ? cOUIEditText2 : null).findFocus();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.securityEditText = (COUIEditText) requireViewById(R.id.securityEditText);
        setInputFilterLength$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(16);
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        cOUIEditText.setKeyListener(TextKeyListener.getInstance());
        COUIEditText cOUIEditText2 = this.securityEditText;
        if (cOUIEditText2 == null) {
            cOUIEditText2 = null;
        }
        cOUIEditText2.setTextAlignment(5);
        cOUIEditText.setInputType(129);
        final int i = 1;
        cOUIEditText.setSelected(true);
        final int i2 = 0;
        cOUIEditText.setShowSoftInputOnFocus(false);
        this.mInputConnection = cOUIEditText.onCreateInputConnection(new EditorInfo());
        COUIEditText cOUIEditText3 = this.securityEditText;
        if (cOUIEditText3 == null) {
            cOUIEditText3 = null;
        }
        cOUIEditText3.setCustomInsertionActionModeCallback(new ActionMode.Callback() { // from class: com.oplus.systemui.subdisplay.security.widget.SubEditInputWidget$disableShowActionMenu$1
            private final void onDestroyActionMode$com$oplus$systemui$subdisplay$security$widget$SubEditInputWidget$disableShowActionMenu$1(ActionMode actionMode) {
            }

            private final void onDestroyActionMode$com$oplus$systemui$subdisplay$security$widget$SubEditInputWidget$disableShowActionMenu$2(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                switch (i2) {
                }
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                switch (i2) {
                }
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final void onDestroyActionMode(ActionMode actionMode) {
                int i3 = i2;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                switch (i2) {
                }
                return false;
            }
        });
        COUIEditText cOUIEditText4 = this.securityEditText;
        if (cOUIEditText4 == null) {
            cOUIEditText4 = null;
        }
        cOUIEditText4.setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: com.oplus.systemui.subdisplay.security.widget.SubEditInputWidget$disableShowActionMenu$1
            private final void onDestroyActionMode$com$oplus$systemui$subdisplay$security$widget$SubEditInputWidget$disableShowActionMenu$1(ActionMode actionMode) {
            }

            private final void onDestroyActionMode$com$oplus$systemui$subdisplay$security$widget$SubEditInputWidget$disableShowActionMenu$2(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                switch (i) {
                }
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                switch (i) {
                }
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public final void onDestroyActionMode(ActionMode actionMode) {
                int i3 = i;
            }

            @Override // android.view.ActionMode.Callback
            public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                switch (i) {
                }
                return false;
            }
        });
        this.kgdSecurityNumericOk = (ImageView) requireViewById(R.id.kgd_security_numeric_ok);
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            ImageView imageView = this.kgdSecurityNumericOk;
            (imageView != null ? imageView : null).setImageResource(R.drawable.kgd_security_numeric_ok_rtl);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        return cOUIEditText.requestFocus(i, rect);
    }

    public final void removeTextChangedListener(TextWatcher textWatcher) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        cOUIEditText.removeTextChangedListener(textWatcher);
    }

    public final void resetPasswordText(boolean z) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        cOUIEditText.setText("");
        if (z) {
            getShakeAnimator().start();
        }
    }

    public final void sendKeyEvent(int i) {
        KeyEvent keyEvent = new KeyEvent(0, i);
        keyEvent.setFlags(4);
        InputConnection inputConnection = this.mInputConnection;
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(keyEvent);
        }
    }

    public final void sendNumKeyEvent(int i) {
        if (i >= 0) {
            Integer[] numArr = this.mNumKeyEvents;
            if (i < numArr.length) {
                sendKeyEvent(numArr[i].intValue());
            }
        }
    }

    public final void setInputFilterLength$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(int i) {
        if (i != 0) {
            COUIEditText cOUIEditText = this.securityEditText;
            if (cOUIEditText == null) {
                cOUIEditText = null;
            }
            cOUIEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public final void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        cOUIEditText.setOnEditorActionListener(onEditorActionListener);
    }

    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        setEnabled(z);
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        cOUIEditText.setEnabled(z);
        cOUIEditText.setFocusable(z);
        cOUIEditText.setFocusableInTouchMode(z);
        if (z) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            post(anonymousClass2);
        } else {
            COUIEditText cOUIEditText2 = this.securityEditText;
            (cOUIEditText2 != null ? cOUIEditText2 : null).clearFocus();
        }
        if (z2) {
            getShakeAnimator().cancel();
        }
    }
}
