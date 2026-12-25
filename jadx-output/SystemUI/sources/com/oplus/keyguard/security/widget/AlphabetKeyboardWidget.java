package com.oplus.keyguard.security.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.oplus.securitykeyboardui.COUIKeyboardHelper;
import com.oplus.securitykeyboardui.COUIKeyboardView;
import com.oplus.securitykeyboardui.SecurityKeyboard;
import com.oplus.securitykeyboardui.SecurityKeyboardView;
import com.oplus.securitykeyboardui.util.ScreenConfigUtil;
import com.oplus.securitykeyboardui.util.VibrateUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AlphabetKeyboardWidget extends COUIKeyboardView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AlphabetKeyboardWidget";
    private final String backLabel;
    private final Drawable doneIcon;
    public int endKeyState;
    private COUIKeyboardHelper keyboardHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AlphabetKeyboardWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.backLabel = context.getString(R.string.kg_back_label);
        this.doneIcon = context.getDrawable(R.drawable.coui_security_password_end_key_default);
        this.endKeyState = 1;
    }

    public final int getEndKeyState() {
        return this.endKeyState;
    }

    public final void initKeyboard() {
        int i;
        Context applicationContext = getContext().getApplicationContext();
        SecurityKeyboardView keyboardView = getKeyboardView();
        COUIKeyboardHelper cOUIKeyboardHelper = new COUIKeyboardHelper();
        cOUIKeyboardHelper.mKeyboardState = 0;
        ArrayList arrayList = new ArrayList();
        cOUIKeyboardHelper.mKeyboards = arrayList;
        cOUIKeyboardHelper.mEnableHaptics = true;
        cOUIKeyboardHelper.mPlayVoice = true;
        cOUIKeyboardHelper.mIsUseSeparateKeyboard = false;
        cOUIKeyboardHelper.mIsFoldScreen = false;
        cOUIKeyboardHelper.mIsPadScreen = false;
        ArrayList arrayList2 = new ArrayList();
        cOUIKeyboardHelper.mContext = applicationContext;
        if (Settings.System.getInt(applicationContext.getContentResolver(), "use_separate_keyboard", 0) != 0) {
            cOUIKeyboardHelper.mIsUseSeparateKeyboard = true;
        }
        cOUIKeyboardHelper.mIsFoldScreen = ScreenConfigUtil.isFoldScreen(applicationContext);
        boolean zIsPad = ScreenConfigUtil.isPad();
        cOUIKeyboardHelper.mIsPadScreen = zIsPad;
        if (!zIsPad && Settings.System.getInt(applicationContext.getContentResolver(), "input_method_key_vibration", 0) == 0) {
            cOUIKeyboardHelper.mEnableHaptics = false;
        }
        int i2 = applicationContext.getResources().getConfiguration().screenWidthDp;
        int i3 = applicationContext.getResources().getConfiguration().screenHeightDp;
        int i4 = applicationContext.getResources().getConfiguration().orientation;
        StringBuilder sb = new StringBuilder("mIsFoldScreen: ");
        sb.append(cOUIKeyboardHelper.mIsFoldScreen);
        sb.append(" mIsPadScreen: ");
        sb.append(cOUIKeyboardHelper.mIsPadScreen);
        sb.append(" mEnableHaptics: ");
        PromptIconState$$ExternalSyntheticOutline0.m(i2, " screenWidthDp: ", " screenHeightDp: ", sb, cOUIKeyboardHelper.mEnableHaptics);
        sb.append(i3);
        sb.append(" orientation: ");
        sb.append(i4);
        Log.d("KeyboardHelper", sb.toString());
        if (cOUIKeyboardHelper.mIsPadScreen) {
            arrayList2.add(Integer.valueOf(R.xml.pad_kbd_numeric));
            arrayList2.add(Integer.valueOf(R.xml.pad_kbd_qwerty));
            arrayList2.add(Integer.valueOf(R.xml.pad_kbd_symbols));
            arrayList2.add(Integer.valueOf(R.xml.pad_kbd_special_symbols));
            arrayList2.add(Integer.valueOf(R.xml.pad_separate_kbd_qwerty));
            arrayList2.add(Integer.valueOf(R.xml.pad_separate_kbd_symbols));
            i = R.xml.pad_separate_kbd_special_symbols;
        } else if (cOUIKeyboardHelper.mIsFoldScreen) {
            arrayList2.add(Integer.valueOf(R.xml.fold_screen_kbd_numeric));
            arrayList2.add(Integer.valueOf(R.xml.fold_screen_kbd_qwerty));
            arrayList2.add(Integer.valueOf(R.xml.fold_screen_kbd_symbols));
            arrayList2.add(Integer.valueOf(R.xml.fold_screen_kbd_special_symbols));
            arrayList2.add(Integer.valueOf(R.xml.fold_screen_separate_kbd_qwerty));
            arrayList2.add(Integer.valueOf(R.xml.fold_screen_separate_kbd_symbols));
            i = R.xml.fold_screen_separate_kbd_special_symbols;
        } else {
            arrayList2.add(Integer.valueOf(R.xml.kbd_numeric));
            arrayList2.add(Integer.valueOf(R.xml.kbd_qwerty));
            arrayList2.add(Integer.valueOf(R.xml.kbd_symbols));
            arrayList2.add(Integer.valueOf(R.xml.kbd_special_symbols));
            arrayList2.add(Integer.valueOf(R.xml.separate_kbd_qwerty));
            arrayList2.add(Integer.valueOf(R.xml.separate_kbd_symbols));
            i = R.xml.separate_kbd_special_symbols;
        }
        arrayList2.add(Integer.valueOf(i));
        cOUIKeyboardHelper.mKeyboardView = keyboardView;
        keyboardView.setOnKeyboardActionListener(cOUIKeyboardHelper);
        VibrateUtils.isLinearMotorVersion();
        keyboardView.setKeyboardType(1);
        SecurityKeyboard securityKeyboard = new SecurityKeyboard(applicationContext, ((Integer) arrayList2.get(1)).intValue(), 0);
        cOUIKeyboardHelper.mQwertyKeyboard = securityKeyboard;
        securityKeyboard.setKeyboardType(1);
        arrayList.add(cOUIKeyboardHelper.mQwertyKeyboard);
        SecurityKeyboard securityKeyboard2 = new SecurityKeyboard(applicationContext, ((Integer) arrayList2.get(4)).intValue(), 0);
        cOUIKeyboardHelper.mSeparateQwertyKeyboard = securityKeyboard2;
        securityKeyboard2.setKeyboardType(5);
        arrayList.add(cOUIKeyboardHelper.mSeparateQwertyKeyboard);
        SecurityKeyboard securityKeyboard3 = new SecurityKeyboard(applicationContext, ((Integer) arrayList2.get(0)).intValue(), 0);
        cOUIKeyboardHelper.mNumberKeyboard = securityKeyboard3;
        securityKeyboard3.setKeyboardType(3);
        arrayList.add(cOUIKeyboardHelper.mNumberKeyboard);
        SecurityKeyboard securityKeyboard4 = new SecurityKeyboard(applicationContext, ((Integer) arrayList2.get(2)).intValue(), 0);
        cOUIKeyboardHelper.mSymbolsKeyboard = securityKeyboard4;
        securityKeyboard4.setKeyboardType(2);
        arrayList.add(cOUIKeyboardHelper.mSymbolsKeyboard);
        SecurityKeyboard securityKeyboard5 = new SecurityKeyboard(applicationContext, ((Integer) arrayList2.get(5)).intValue(), 0);
        cOUIKeyboardHelper.mSeparateSymbolsKeyboard = securityKeyboard5;
        securityKeyboard5.setKeyboardType(6);
        arrayList.add(cOUIKeyboardHelper.mSeparateSymbolsKeyboard);
        SecurityKeyboard securityKeyboard6 = new SecurityKeyboard(applicationContext, ((Integer) arrayList2.get(3)).intValue(), 0);
        cOUIKeyboardHelper.mSpecialSymbolsKeyboard = securityKeyboard6;
        securityKeyboard6.setKeyboardType(4);
        arrayList.add(cOUIKeyboardHelper.mSpecialSymbolsKeyboard);
        SecurityKeyboard securityKeyboard7 = new SecurityKeyboard(applicationContext, ((Integer) arrayList2.get(6)).intValue(), 0);
        cOUIKeyboardHelper.mSeparatesSpecialSymbolsKeyboard = securityKeyboard7;
        securityKeyboard7.setKeyboardType(7);
        arrayList.add(cOUIKeyboardHelper.mSeparatesSpecialSymbolsKeyboard);
        cOUIKeyboardHelper.setKeyboardMode(1);
        VarHandle.storeStoreFence();
        this.keyboardHelper = cOUIKeyboardHelper;
    }

    @Override // com.oplus.securitykeyboardui.COUIKeyboardView, android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        KgdLogUtil.i(TAG, "onConfigurationChanged()");
        SecurityKeyboardView keyboardView = getKeyboardView();
        keyboardView.setPadding(keyboardView.getPaddingLeft(), keyboardView.getPaddingTop(), keyboardView.getPaddingRight(), keyboardView.getPaddingBottom());
        keyboardView.setKeyboardType(2);
        initKeyboard();
        updateEndKey(this.endKeyState, true);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        getTopView().setVisibility(8);
        SecurityKeyboardView keyboardView = getKeyboardView();
        keyboardView.setPadding(keyboardView.getPaddingLeft(), keyboardView.getResources().getDimensionPixelOffset(R.dimen.kgd_security_password_keyboard_padding_top) + keyboardView.getPaddingTop(), keyboardView.getPaddingRight(), keyboardView.getResources().getDimensionPixelOffset(R.dimen.kgd_security_password_keyboard_padding_bottom) + keyboardView.getPaddingBottom());
        keyboardView.setKeyboardType(2);
        initKeyboard();
    }

    public final void setEndKeyState(int i) {
        this.endKeyState = i;
    }

    public final void updateEndKey(int i, boolean z) throws Resources.NotFoundException {
        COUIKeyboardHelper cOUIKeyboardHelper;
        KgdLogUtil.i(TAG, "updateEndKey state: " + i + ", forceUpdate: " + z);
        if ((this.endKeyState != i || z) && (cOUIKeyboardHelper = this.keyboardHelper) != null) {
            SecurityKeyboardView securityKeyboardView = cOUIKeyboardHelper.mKeyboardView;
            this.endKeyState = i;
            if (i != 2) {
                Drawable drawable = this.doneIcon;
                if (drawable != null) {
                    ArrayList arrayList = cOUIKeyboardHelper.mKeyboards;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        Iterator<SecurityKeyboard.Key> it = ((SecurityKeyboard) obj).getKeys().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                SecurityKeyboard.Key next = it.next();
                                if (next.codes[0] == 10) {
                                    next.label = null;
                                    next.icon = drawable;
                                    break;
                                }
                            }
                        }
                    }
                    securityKeyboardView.invalidateAllKeys();
                    return;
                }
                return;
            }
            String str = this.backLabel;
            if (str != null) {
                cOUIKeyboardHelper.mContext.getResources().getText(R.string.sku_ime_action_done);
                ArrayList arrayList2 = cOUIKeyboardHelper.mKeyboards;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    Iterator<SecurityKeyboard.Key> it2 = ((SecurityKeyboard) obj2).getKeys().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            SecurityKeyboard.Key next2 = it2.next();
                            if (next2.codes[0] == 10) {
                                next2.label = str;
                                next2.icon = null;
                                break;
                            }
                        }
                    }
                }
                securityKeyboardView.invalidateAllKeys();
            }
        }
    }
}
