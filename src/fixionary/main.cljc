(ns fixionary.main
  (:require [hyperfiddle.electric3 :as e]
            [hyperfiddle.electric-dom3 :as dom]))

(defonce !current-page (atom :home))
(defonce !current-article (atom nil))

(def articles
  [{:title "용의 은신처"
    :subtitle "진홍 산맥 깊은 곳의 전설적인 동굴"
    :thumbnail "/images/dragon.png"
    :markdown "![붉은 용이 황금 더미 위에서 잠들어 있는 모습](/images/dragon.png)

진홍 산맥 깊은 곳에는 지역 주민들이 용의 은신처라고 부르는 동굴이 있다. 고대 문헌에는 수세기 동안 이곳에서 잠들어 있으며 상상할 수 없는 부를 지키고 있는 거대한 용에 대한 이야기가 전해진다.

이 깊은 곳으로 모험을 떠난 자 중 살아 돌아와 이야기를 전하는 이는 거의 없다. 입구는 그을린 돌과 유황 냄새로 표시되어 있다. 지역 민담은 가장 용감한 기사들조차 이곳에서 파멸을 맞이했다고 경고한다.

> \"용은 잠들어 있지만, 그 꿈은 불과 황금으로 가득하다.\"

## 주요 특징

- 고대 룬문자가 새겨진 그을린 입구
- 유황 냄새와 억압적인 열기
- 보물로 가득 찬 울리는 방들
- 붉은 베르미스랙스의 영원한 잠"}])

(e/defn HomePage []
  (e/client
    (dom/style
      (dom/text "@keyframes pulsate { 0%, 100% { transform: perspective(500px) rotateX(0deg) scale(1); } 50% { transform: perspective(500px) rotateX(10deg) scale(1.03); } }"))
    (dom/main
      (dom/props {:style {:max-width "1200px"
                          :margin "0 auto"
                          :padding "2rem"}})
      (dom/header
        (dom/props {:style {:text-align "center"
                            :margin-bottom "3rem"}})
        (dom/img
          (dom/props {:src "/images/fixionary-logo.png"
                      :alt "Fixionary"
                      :style {:width "150px"
                              :height "150px"
                              :transition "transform 2.5s ease"
                              :cursor "pointer"
                              :animation "pulsate 3s ease-in-out infinite"}})
          (dom/On "mouseenter" #(set! (.-transform (.-style (.-target %))) "perspective(500px) rotateX(25deg) scale(1.05)") nil)
          (dom/On "mouseleave" #(set! (.-transform (.-style (.-target %))) "perspective(500px) rotateX(0deg) scale(1)") nil)))
      (dom/section
        (dom/props {:style {:display "grid"
                            :grid-template-columns "repeat(auto-fill, minmax(300px, 1fr))"
                            :gap "2rem"}})
        (dom/article
          (dom/props {:style {:cursor "pointer"
                              :border "1px solid #e0e0e0"
                              :border-radius "8px"
                              :overflow "hidden"
                              :box-shadow "0 2px 8px rgba(0,0,0,0.08)"
                              :transition "transform 0.2s"}})
          (dom/On "click" (fn [_] (reset! !current-page :article)) nil)
          (dom/img
            (dom/props {:src "/images/dragon.png"
                        :alt "용의 은신처"
                        :style {:width "100%"
                                :height "200px"
                                :object-fit "cover"
                                :pointer-events "none"}}))
          (dom/div
            (dom/props {:style {:padding "1.5rem"
                                :pointer-events "none"}})
            (dom/h2
              (dom/props {:style {:margin "0 0 0.5rem 0"
                                  :font-size "1.5rem"
                                  :font-family "Georgia, serif"}})
              (dom/text "용의 은신처"))
            (dom/p
              (dom/props {:style {:margin "0"
                                  :color "#666"
                                  :font-size "0.9rem"}})
              (dom/text "진홍 산맥 깊은 곳의 전설적인 동굴"))))))))

(e/defn Article []
  (e/client
    (dom/style
      (dom/text "@keyframes pulsate { 0%, 100% { transform: perspective(500px) rotateX(0deg) scale(1); } 50% { transform: perspective(500px) rotateX(10deg) scale(1.03); } }"))
    (dom/article
      (dom/props {:style {:max-width "700px"
                          :margin "3rem auto"
                          :padding "2.5rem"
                          :font-family "Georgia, serif"
                          :line-height "1.8"
                          :background "#fefefe"
                          :border "1px solid #e0e0e0"
                          :border-radius "4px"
                          :box-shadow "0 2px 8px rgba(0,0,0,0.08)"
                          :position "relative"}})
      (dom/img
        (dom/props {:src "/images/fixionary-logo.png"
                    :alt "Fixionary"
                    :style {:position "absolute"
                            :top "2.2rem"
                            :right "1.5rem"
                            :width "80px"
                            :height "80px"
                            :opacity "0.9"
                            :cursor "pointer"
                            :transition "transform 2.5s ease"}})
        (dom/On "click" (fn [_] (reset! !current-page :home)) nil)
        (dom/On "mouseenter" #(set! (.-transform (.-style (.-target %))) "perspective(500px) rotateX(25deg) scale(1.05)") nil)
        (dom/On "mouseleave" #(set! (.-transform (.-style (.-target %))) "perspective(500px) rotateX(0deg) scale(1)") nil))
      (dom/header
        (dom/props {:style {:margin-bottom "2.5rem"
                            :padding-bottom "1rem"
                            :border-bottom "2px solid #333"}})
        (dom/h1
          (dom/props {:style {:font-size "2.75rem"
                              :margin "0"
                              :font-weight "400"
                              :color "#1a1a1a"
                              :letter-spacing "-0.02em"}})
          (dom/text "용의 은신처"))
        (dom/p
          (dom/props {:style {:margin "0.5rem 0 0 0"
                              :font-size "0.9rem"
                              :color "#666"
                              :font-style "italic"}})
          (dom/text "진홍 산맥 깊은 곳의 전설적인 동굴")))
      (dom/section
        (dom/figure
          (dom/props {:style {:margin "0 0 2rem 0"}})
          (dom/img
            (dom/props {:src "/images/dragon.png"
                        :alt "붉은 용이 황금 더미 위에서 잠들어 있는 모습"
                        :style {:width "100%"
                                :border-radius "4px"
                                :box-shadow "0 4px 12px rgba(0,0,0,0.15)"}})))
        (dom/p
          (dom/props {:style {:font-size "1.1rem"
                              :margin "0 0 1.5rem 0"
                              :color "#2a2a2a"}})
          (dom/text "진홍 산맥 깊은 곳에는 지역 주민들이 용의 은신처라고 부르는 동굴이 있다. "
                    "고대 문헌에는 수세기 동안 이곳에서 잠들어 있으며 "
                    "상상할 수 없는 부를 지키고 있는 거대한 용에 대한 이야기가 전해진다."))
        (dom/p
          (dom/props {:style {:font-size "1.1rem"
                              :margin "0 0 1.5rem 0"
                              :color "#2a2a2a"}})
          (dom/text "이 깊은 곳으로 모험을 떠난 자 중 살아 돌아와 이야기를 전하는 이는 거의 없다. "
                    "입구는 그을린 돌과 유황 냄새로 표시되어 있다. "
                    "지역 민담은 가장 용감한 기사들조차 이곳에서 파멸을 맞이했다고 경고한다."))
        (dom/blockquote
          (dom/props {:style {:margin "2rem 0"
                              :padding "1rem 1.5rem"
                              :border-left "4px solid #d4af37"
                              :background "#f9f9f9"
                              :font-style "italic"
                              :color "#555"}})
          (dom/text "\"용은 잠들어 있지만, 그 꿈은 불과 황금으로 가득하다.\""))
        (dom/h2
          (dom/props {:style {:font-size "1.6rem"
                              :margin "2rem 0 1rem 0"
                              :font-weight "400"
                              :color "#333"}})
          (dom/text "주요 특징"))
        (dom/ul
          (dom/props {:style {:margin "0 0 1.5rem 0"
                              :padding-left "2rem"
                              :color "#2a2a2a"
                              :font-size "1.1rem"}})
          (dom/li (dom/text "고대 룬문자가 새겨진 그을린 입구"))
          (dom/li (dom/text "유황 냄새와 억압적인 열기"))
          (dom/li (dom/text "보물로 가득 찬 울리는 방들"))
          (dom/li (dom/text "붉은 베르미스랙스의 영원한 잠")))
        (dom/footer
          (dom/props {:style {:margin-top "3rem"
                              :padding-top "1rem"
                              :border-top "1px solid #ddd"
                              :font-size "0.85rem"
                              :color "#888"}})
          (dom/text "마지막 편집: 없음 | 기여자: 없음"))))))

(e/defn Main [ring-request]
  (e/client
    (binding [dom/node js/document.body]
      (dom/div ; mandatory wrapper for Electric node ordering
        (case (e/watch !current-page)
          :home (HomePage)
          :article (Article))))))

(defn electric-boot [ring-request]
  #?(:clj  (e/boot-server {} Main (e/server ring-request))  ; inject server-only ring-request
     :cljs (e/boot-client {} Main (e/server (e/amb)))))     ; symmetric – same arity – no-value hole in place of server-only ring-request
