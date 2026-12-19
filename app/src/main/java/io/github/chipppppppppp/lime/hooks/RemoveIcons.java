package io.github.chipppppppppp.lime.hooks;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;

import io.github.chipppppppppp.lime.HookEnv;

public class RemoveIcons implements IHook {
    @Override
    public void hook(HookEnv env) throws Throwable {
        env.hookMethod(
                env.findClass("jp.naver.line.android.activity.main.MainActivity"),
                "onResume",
                new Class<?>[0],
                chain -> {
                    Activity activity = (Activity) chain.getThisObject();
                    boolean distribute = env.options.distributeEvenly.checked;

                    if (env.options.removeVoom.checked) {
                        hideTab(activity, "bnb_timeline", "bnb_timeline_spacer", distribute);
                    }
                    if (env.options.removeWallet.checked) {
                        hideTab(activity, "bnb_wallet", "bnb_wallet_spacer", distribute);
                    }
                    if (env.options.removeCommerce.checked) {
                        hideTab(activity, "bnb_commerce_tw", "bnb_commerce_tw_spacer", distribute);
                    }
                    if (env.options.removeNewsOrCall.checked) {
                        hideTab(activity, "bnb_news", "bnb_news_spacer", distribute);
                        hideTab(activity, "bnb_call", "bnb_call_spacer", distribute);
                    }

                    if (env.options.extendClickableArea.checked) {
                        int mainTabContainerResId = activity.getResources().getIdentifier("main_tab_container", "id", activity.getPackageName());
                        ViewGroup mainTabContainer = mainTabContainerResId != 0
                                ? (ViewGroup) activity.findViewById(mainTabContainerResId) : null;
                        if (mainTabContainer != null) {
                            for (int i = 2; i < mainTabContainer.getChildCount(); i += 2) {
                                ViewGroup icon = (ViewGroup) mainTabContainer.getChildAt(i);
                                ViewGroup.LayoutParams layoutParams = icon.getLayoutParams();
                                layoutParams.width = 0;
                                icon.setLayoutParams(layoutParams);

                                View clickableArea = icon.getChildAt(icon.getChildCount() - 1);
                                layoutParams = clickableArea.getLayoutParams();
                                layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
                                clickableArea.setLayoutParams(layoutParams);
                            }
                        }
                    }
                    return chain.proceed();
                }
        );
    }

    private void hideTab(Activity activity, String idName, String spacerIdName, boolean hideSpacer) {
        int resId = activity.getResources().getIdentifier(idName, "id", activity.getPackageName());
        View view = resId != 0 ? activity.findViewById(resId) : null;
        if (view != null) view.setVisibility(View.GONE);
        if (!hideSpacer) return;
        int spacerResId = activity.getResources().getIdentifier(spacerIdName, "id", activity.getPackageName());
        View spacer = spacerResId != 0 ? activity.findViewById(spacerResId) : null;
        if (spacer != null) spacer.setVisibility(View.GONE);
    }
}
