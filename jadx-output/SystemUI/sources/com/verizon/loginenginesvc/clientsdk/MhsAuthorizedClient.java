package com.verizon.loginenginesvc.clientsdk;

import com.oplus.systemui.qs.utils.QsOperatorUtils;
import com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MhsAuthorizedClient extends LoginSvcClient {
    public QsOperatorUtils.MhsAuthorizedClientCallback mCallback;

    @Override // com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient
    public final JSONObject buildJsonRequest() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("calling-package", this.mContext.getPackageName());
        jSONObject.put("operation", getOperationName());
        Integer num = this.mTargetSubscriptionId;
        if (num != null) {
            jSONObject.put("subscription-id", num.intValue());
        }
        return jSONObject;
    }

    @Override // com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient
    public String getOperationName() {
        return "MobileHotspotAuthorized";
    }
}
