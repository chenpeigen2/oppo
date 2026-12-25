package com.oplus.ovoiceskillservice;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.ovoicecommon.bean.ISkillCard;
import com.oplus.ovoicecommon.bean.SkillCard;
import com.oplus.ovoicecommon.bean.TTSPayload;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class SkillSession implements ISkillSession {
    private static final String TAG = "OVSS.SkillSession";
    String mActionID;
    String mCmdData;
    String mCommand;
    String mContextType;
    Map<String, String> mParameters;
    String mSessionCode;
    SkillActionListener mSkillActionListener;
    String mUri;

    public SkillSession(String str, String str2, SkillActionListener skillActionListener) {
        this.mSessionCode = str;
        this.mActionID = str2;
        this.mSkillActionListener = skillActionListener;
    }

    @Override // com.oplus.ovoiceskillservice.ISkillSession
    public void cancel() {
        Log.e(TAG, "cancel");
        SkillActionListener skillActionListener = this.mSkillActionListener;
        if (skillActionListener != null) {
            skillActionListener.onCancel(this);
        }
    }

    public void changeValue(String str) {
        Log.e(TAG, "changeValue:" + str);
        Log.e(TAG, "mSkillActionListener:" + this.mSkillActionListener);
        SkillActionListener skillActionListener = this.mSkillActionListener;
        if (skillActionListener != null) {
            skillActionListener.onValueChanged(this, str);
        }
    }

    @Override // com.oplus.ovoiceskillservice.ISkillSession
    public boolean completeAction(int i, ISkillCard iSkillCard) {
        ISkillCard iSkillCard2 = iSkillCard;
        if (iSkillCard == null) {
            SkillCard skillCard = new SkillCard();
            TTSPayload tTSPayload = new TTSPayload();
            tTSPayload.mCardType = "TTS";
            skillCard.setPayload(tTSPayload);
            tTSPayload.setTtsText("");
            iSkillCard2 = skillCard;
        }
        if (OVoiceSkillProxy.getInstance().getOVoiceSkillService() == null) {
            Log.e(TAG, "mOVoiceSkillService is null");
            return false;
        }
        ExifInterface$$ExternalSyntheticOutline1.m(i, "completeAction, result:", TAG);
        try {
            OVoiceSkillProxy.getInstance().getOVoiceSkillService().onResult(this.mSessionCode, i, iSkillCard2.toString());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.oplus.ovoiceskillservice.ISkillSession
    public void finish() {
        Log.e(TAG, "finish");
        this.mSkillActionListener = null;
    }

    @Override // com.oplus.ovoiceskillservice.ISkillSession
    public String getActionID() {
        return this.mActionID;
    }

    @Override // com.oplus.ovoiceskillservice.ISkillSession
    public Map<String, String> getParameters() {
        return this.mParameters;
    }

    @Override // com.oplus.ovoiceskillservice.ISkillSession
    public void setParameters(Map<String, String> map) {
        this.mParameters = map;
    }

    public SkillSession(String str, String str2) {
        this.mSessionCode = str;
        this.mActionID = str2;
    }

    @Override // com.oplus.ovoiceskillservice.ISkillSession
    public boolean completeAction() {
        return completeAction(0, null);
    }
}
