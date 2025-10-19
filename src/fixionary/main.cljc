(ns fixionary.main
  (:require [hyperfiddle.electric3 :as e]
            [hyperfiddle.electric-dom3 :as dom :refer [props text On article header h1 h2 p section figure img blockquote ul li footer link div]]))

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

(e/defn Article []
  (e/client
    (article
      (img
        (props {:src "/images/fixionary-logo.png"
                :alt "Fixionary"
                :class "article-logo"})
        (On "click" (fn [_] (reset! !current-page :home)) nil)
        (On "mouseenter" #(set! (.-transform (.-style (.-target %))) "perspective(500px) rotateX(25deg) scale(1.05)") nil)
        (On "mouseleave" #(set! (.-transform (.-style (.-target %))) "perspective(500px) rotateX(0deg) scale(1)") nil))
      (header
        (h1 (text "용의 은신처"))
        (p (text "진홍 산맥 깊은 곳의 전설적인 동굴")))
      (section
        (figure
          (img
            (props {:src "/images/dragon.png"
                    :alt "붉은 용이 황금 더미 위에서 잠들어 있는 모습"})))
        (p
          (text "진홍 산맥 깊은 곳에는 지역 주민들이 용의 은신처라고 부르는 동굴이 있다. "
                "고대 문헌에는 수세기 동안 이곳에서 잠들어 있으며 "
                "상상할 수 없는 부를 지키고 있는 거대한 용에 대한 이야기가 전해진다."))
        (p
          (text "이 깊은 곳으로 모험을 떠난 자 중 살아 돌아와 이야기를 전하는 이는 거의 없다. "
                "입구는 그을린 돌과 유황 냄새로 표시되어 있다. "
                "지역 민담은 가장 용감한 기사들조차 이곳에서 파멸을 맞이했다고 경고한다."))
        (blockquote
          (text "\"용은 잠들어 있지만, 그 꿈은 불과 황금으로 가득하다.\""))
        (h2 (text "주요 특징"))
        (ul
          (li (text "고대 룬문자가 새겨진 그을린 입구"))
          (li (text "유황 냄새와 억압적인 열기"))
          (li (text "보물로 가득 찬 울리는 방들"))
          (li (text "붉은 베르미스랙스의 영원한 잠")))
        (footer
          (text "마지막 편집: 없음 | 기여자: 없음"))))))

(e/defn Main [ring-request]
  (e/client
    (binding [dom/node js/document.body]
      (link (props {:rel "stylesheet" :href "/styles.css"}))
      (div ; mandatory wrapper for Electric node ordering
        (Article)))))

(defn electric-boot [ring-request]
  #?(:clj  (e/boot-server {} Main (e/server ring-request))  ; inject server-only ring-request
     :cljs (e/boot-client {} Main (e/server (e/amb)))))     ; symmetric – same arity – no-value hole in place of server-only ring-request
