package com.oplus.ovoiceskillservice;

import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SkillActionListenerWrapper extends SkillActionListener {
    private static final String TAG = "OVSS.SkillActionListenerWrapper";
    private Map<String, Method> cardObservers;
    private SkillActionListener listener;
    private Map<String, String> parameters;
    private Map<String, Method> regActions;

    public SkillActionListenerWrapper(SkillActionListener skillActionListener) {
        this.listener = skillActionListener;
    }

    private void invokeCardObserver(SkillSession skillSession, String str) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?>[] parameterTypes;
        try {
            Map<String, Method> map = this.cardObservers;
            if (map != null && !map.isEmpty() && str != null) {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("cardType");
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString("payload"));
                int iHashCode = string.hashCode();
                if (iHashCode != 1242559665) {
                    if (iHashCode != 1966849656 || !string.equals("SeekbarResult")) {
                        return;
                    }
                } else if (!string.equals("ToggleResult")) {
                    return;
                }
                String string2 = jSONObject2.getString("itemName");
                String string3 = jSONObject2.getString("itemValue");
                Method method = this.cardObservers.get(string2);
                if (method == null || (parameterTypes = method.getParameterTypes()) == null || parameterTypes.length != 2) {
                    return;
                }
                if (!parameterTypes[1].equals(Boolean.class) && !parameterTypes[1].equals(Boolean.TYPE)) {
                    if (!parameterTypes[1].equals(Integer.class) && !parameterTypes[1].equals(Integer.TYPE)) {
                        if (!parameterTypes[1].equals(Float.class) && !parameterTypes[1].equals(Float.TYPE)) {
                            if (parameterTypes[1].equals(String.class)) {
                                method.invoke(this.listener, skillSession, string3);
                                return;
                            } else {
                                if (parameterTypes[1].equals(List.class)) {
                                    return;
                                }
                                parameterTypes[1].equals(Set.class);
                                return;
                            }
                        }
                        method.invoke(this.listener, skillSession, Float.valueOf(Float.parseFloat(string3)));
                        return;
                    }
                    method.invoke(this.listener, skillSession, Integer.valueOf(Integer.parseInt(string3)));
                    return;
                }
                method.invoke(this.listener, skillSession, Boolean.valueOf(Boolean.parseBoolean(string3)));
                return;
            }
            Log.e(TAG, "cardObservers or json is empty");
        } catch (Exception e) {
            Log.e(TAG, "invokeCardObserver error", e);
        }
    }

    public SkillActionListener getListener() {
        return this.listener;
    }

    @Override // com.oplus.ovoiceskillservice.SkillActionListener
    public void onActionExecution(ISkillSession iSkillSession, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method;
        Log.d(TAG, "onActionExecution");
        try {
            SkillActionListener skillActionListener = this.listener;
            if (skillActionListener != null) {
                skillActionListener.onActionExecution(iSkillSession, str);
            }
            String actionID = iSkillSession.getActionID();
            Log.d(TAG, "actionId: " + actionID);
            if (actionID == null || (method = this.regActions.get(actionID)) == null) {
                return;
            }
            try {
                method.invoke(this.listener, iSkillSession, str);
            } catch (Exception e) {
                Log.e(TAG, "method.invoke error", e);
            }
        } catch (Exception e2) {
            Log.e(TAG, LockScreenStatisticUtil.REPORT_ERROR, e2);
        }
    }

    @Override // com.oplus.ovoiceskillservice.SkillActionListener
    public void onCancel(ISkillSession iSkillSession) {
        Log.d(TAG, "onCancel");
        try {
            SkillActionListener skillActionListener = this.listener;
            if (skillActionListener != null) {
                skillActionListener.onCancel(iSkillSession);
            }
        } catch (Exception e) {
            Log.e(TAG, LockScreenStatisticUtil.REPORT_ERROR, e);
        }
    }

    @Override // com.oplus.ovoiceskillservice.SkillActionListener
    public void onSessionCreated(ISkillSession iSkillSession) {
        Log.d(TAG, "skillSession:" + iSkillSession);
        try {
            iSkillSession.setParameters(this.parameters);
            Log.d(TAG, "listener:" + this.listener);
            SkillActionListener skillActionListener = this.listener;
            if (skillActionListener != null) {
                skillActionListener.onSessionCreated(iSkillSession);
            }
        } catch (Exception e) {
            Log.e(TAG, LockScreenStatisticUtil.REPORT_ERROR, e);
        }
    }

    @Override // com.oplus.ovoiceskillservice.SkillActionListener
    public void onValueChanged(ISkillSession iSkillSession, String str) {
        Fragment$5$$ExternalSyntheticOutline0.m("onValueChanged, json:", str, TAG);
        try {
            SkillActionListener skillActionListener = this.listener;
            if (skillActionListener != null) {
                skillActionListener.onValueChanged(iSkillSession, str);
                invokeCardObserver((SkillSession) iSkillSession, str);
            }
        } catch (Exception e) {
            Log.e(TAG, LockScreenStatisticUtil.REPORT_ERROR, e);
        }
    }

    public void setCardObservers(Map<String, Method> map) {
        this.cardObservers = map;
    }

    public void setParameters(Map<String, String> map) {
        this.parameters = map;
    }

    public void setRegActions(Map<String, Method> map) {
        this.regActions = map;
    }
}
