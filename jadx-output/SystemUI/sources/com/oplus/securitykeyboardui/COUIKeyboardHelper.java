package com.oplus.securitykeyboardui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplus.securitykeyboardui.SecurityKeyboard;
import com.oplus.securitykeyboardui.SecurityKeyboardView;
import com.oplus.securitykeyboardui.util.VibrateUtils;
import java.util.ArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* loaded from: classes8.dex */
public final class COUIKeyboardHelper implements SecurityKeyboardView.OnKeyboardActionListener {
    public AudioManager mAudioManager;
    public Context mContext;
    public boolean mEnableHaptics;
    public boolean mIsFoldScreen;
    public boolean mIsPadScreen;
    public boolean mIsUseSeparateKeyboard;
    public int mKeyboardState;
    public SecurityKeyboardView mKeyboardView;
    public ArrayList mKeyboards;
    public SecurityKeyboard mNumberKeyboard;
    public boolean mPlayVoice;
    public SecurityKeyboard mQwertyKeyboard;
    public SecurityKeyboard mSeparateQwertyKeyboard;
    public SecurityKeyboard mSeparateSymbolsKeyboard;
    public SecurityKeyboard mSeparatesSpecialSymbolsKeyboard;
    public Drawable mShiftIcon;
    public Drawable mShiftLockIcon;
    public Drawable mShiftedIcon;
    public SecurityKeyboard mSpecialSymbolsKeyboard;
    public SecurityKeyboard mSymbolsKeyboard;

    private AudioManager getAudioManager() {
        SecurityKeyboardView securityKeyboardView = this.mKeyboardView;
        if (securityKeyboardView == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("getAudioManager called when there is no mView");
            return null;
        }
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) securityKeyboardView.getContext().getSystemService("audio");
        }
        return this.mAudioManager;
    }

    private int getFoldScreenStatus() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), "oplus_system_folding_mode", -1);
    }

    private void setVoiceEanble(boolean z) {
        this.mPlayVoice = z;
    }

    public final SecurityKeyboard getCorrespondingKeyboard(SecurityKeyboard securityKeyboard, SecurityKeyboard securityKeyboard2) {
        boolean z = this.mIsFoldScreen;
        boolean z2 = this.mIsUseSeparateKeyboard;
        return (!z ? z2 && this.mContext.getResources().getConfiguration().orientation == 2 : z2 && (this.mContext.getResources().getConfiguration().orientation == 2 || getFoldScreenStatus() == 1)) ? securityKeyboard : securityKeyboard2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleShift(boolean r6) {
        /*
            r5 = this;
            com.oplus.securitykeyboardui.SecurityKeyboardView r0 = r5.mKeyboardView
            com.oplus.securitykeyboardui.SecurityKeyboard r1 = r0.getKeyboard()
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.mQwertyKeyboard
            if (r1 == r2) goto L10
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.mSeparateQwertyKeyboard
            if (r1 != r2) goto Lf
            goto L10
        Lf:
            return
        L10:
            java.lang.String r2 = "handleShift init="
            java.lang.String r3 = " mKeyboardState="
            java.lang.StringBuilder r2 = androidx.slice.widget.RowView$$ExternalSyntheticOutline0.m(r2, r3, r6)
            int r3 = r5.mKeyboardState
            java.lang.String r4 = "KeyboardHelper"
            androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r3, r4, r2)
            int r2 = r5.mKeyboardState
            r3 = 1
            if (r2 != 0) goto L27
            r5.mKeyboardState = r3
            goto L34
        L27:
            r4 = 2
            if (r2 != r3) goto L2f
            if (r6 != 0) goto L31
            r5.mKeyboardState = r4
            goto L34
        L2f:
            if (r2 != r4) goto L34
        L31:
            r6 = 0
            r5.mKeyboardState = r6
        L34:
            r0.setKeyboard(r1)
            r5.updateShiftKeyIcon(r1)
            int r5 = r5.mKeyboardState
            r0.setNewShifted(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.COUIKeyboardHelper.handleShift(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b5  */
    @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onKey(int r11, int[] r12) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.COUIKeyboardHelper.onKey(int, int[]):void");
    }

    @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
    public final void onPress(int i) {
        if (i != 0) {
            if (!this.mEnableHaptics) {
                Log.d("KeyboardHelper", "performHapticFeedback mEnableHaptics is false so return");
            } else if (VibrateUtils.isLinearMotorVersion()) {
                try {
                    LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) this.mContext.getSystemService("linearmotor");
                    if (linearmotorVibrator != null) {
                        linearmotorVibrator.vibrate(new WaveformEffect.Builder().setEffectType(1).build());
                    }
                } catch (Exception e) {
                    PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("vibrate: exception: ", "KeyboardHelper", e);
                } catch (NoClassDefFoundError unused) {
                    Log.e("KeyboardHelper", "vibrate: No class found!");
                }
            } else {
                Log.d("KeyboardHelper", "Linear motors are not supported!");
                this.mKeyboardView.performHapticFeedback(1, 3);
            }
            if (this.mPlayVoice) {
                getAudioManager().playSoundEffect(5);
            }
        }
    }

    @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
    public final void onRelease(int i) {
    }

    @Override // com.oplus.securitykeyboardui.SecurityKeyboardView.OnKeyboardActionListener
    public final void onText(CharSequence charSequence) {
    }

    public void setEnableHaptics(boolean z) {
        this.mEnableHaptics = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setKeyboardMode(int r6) {
        /*
            r5 = this;
            com.oplus.securitykeyboardui.SecurityKeyboardView r0 = r5.mKeyboardView
            java.lang.String r1 = "setKeyboardMode: mode="
            java.lang.String r2 = "KeyboardHelper"
            androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1.m(r6, r1, r2)
            android.content.Context r1 = r5.mContext
            android.content.ContentResolver r1 = r1.getContentResolver()
            java.lang.String r2 = "show_password"
            r3 = 1
            android.provider.Settings.System.getInt(r1, r2, r3)
            r1 = 3
            if (r6 == r3) goto L40
            r2 = 2
            if (r6 == r2) goto L32
            if (r6 == r1) goto L2f
            r2 = 4
            if (r6 == r2) goto L23
            goto L45
        L23:
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.mSpecialSymbolsKeyboard
            com.oplus.securitykeyboardui.SecurityKeyboard r4 = r5.mSeparatesSpecialSymbolsKeyboard
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.getCorrespondingKeyboard(r2, r4)
        L2b:
            r0.setKeyboard(r2)
            goto L45
        L2f:
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.mNumberKeyboard
            goto L2b
        L32:
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.mSymbolsKeyboard
            com.oplus.securitykeyboardui.SecurityKeyboard r4 = r5.mSeparateSymbolsKeyboard
        L36:
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.getCorrespondingKeyboard(r2, r4)
            r0.setKeyboard(r2)
            r5.mKeyboardState = r3
            goto L45
        L40:
            com.oplus.securitykeyboardui.SecurityKeyboard r2 = r5.mQwertyKeyboard
            com.oplus.securitykeyboardui.SecurityKeyboard r4 = r5.mSeparateQwertyKeyboard
            goto L36
        L45:
            if (r6 == r1) goto L49
            r6 = r3
            goto L4a
        L49:
            r6 = 0
        L4a:
            r0.setPreviewEnabled(r6)
            r5.handleShift(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.securitykeyboardui.COUIKeyboardHelper.setKeyboardMode(int):void");
    }

    public void setUseSeparateKeyboard(boolean z) {
        this.mIsUseSeparateKeyboard = z;
    }

    public void setVibratePattern(int i) throws Resources.NotFoundException {
        try {
            this.mContext.getResources().getIntArray(i);
        } catch (Resources.NotFoundException e) {
            if (i != 0) {
                Log.e("KeyboardHelper", "Vibrate pattern missing", e);
            }
        }
    }

    public final void updateShiftKeyIcon(SecurityKeyboard securityKeyboard) {
        SecurityKeyboard.Key key;
        Drawable drawable;
        if (securityKeyboard == this.mQwertyKeyboard || securityKeyboard == this.mSeparateQwertyKeyboard) {
            this.mShiftIcon = this.mContext.getResources().getDrawable(R.drawable.sku_sym_keyboard_shift);
            this.mShiftedIcon = this.mContext.getResources().getDrawable(R.drawable.sku_sym_keyboard_shift_shifted);
            this.mShiftLockIcon = this.mContext.getResources().getDrawable(R.drawable.sku_sym_keyboard_shift_locked);
            int shiftKeyIndex = securityKeyboard.getShiftKeyIndex();
            int i = this.mKeyboardState;
            if (i == 0) {
                key = securityKeyboard.getKeys().get(shiftKeyIndex);
                drawable = this.mShiftIcon;
            } else if (i == 1) {
                key = securityKeyboard.getKeys().get(shiftKeyIndex);
                drawable = this.mShiftedIcon;
            } else {
                if (i != 2) {
                    return;
                }
                key = securityKeyboard.getKeys().get(shiftKeyIndex);
                drawable = this.mShiftLockIcon;
            }
            key.icon = drawable;
        }
    }
}
