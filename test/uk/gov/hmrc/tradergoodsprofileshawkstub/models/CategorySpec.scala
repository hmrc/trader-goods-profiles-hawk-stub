/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.tradergoodsprofileshawkstub.models

import org.scalatest.freespec.AnyFreeSpec
import org.scalatest.matchers.must.Matchers
import play.api.libs.json._

class CategorySpec extends AnyFreeSpec with Matchers {

  private val expected: Seq[(Category, Int)] = Seq(
    Category.Excluded   -> 1,
    Category.Controlled -> 2,
    Category.Standard   -> 3
  )

  "Category" - {

    "must contain all expected values" in {
      Category.values.toSeq must contain theSameElementsAs expected.map(_._1)
    }

    expected.foreach { case (category, json) =>
      s"must write $category as $json" in {
        Json.toJson(category) mustBe JsNumber(json)
      }

      s"must read $json as $category" in {
        JsNumber(json).as[Category] mustBe category
      }
    }

    "must fail to read an unknown value" in {
      JsNumber(4).validate[Category] mustBe a[JsError]
    }

    "must fail to read a non-integer value" in {
      JsNumber(BigDecimal("1.5")).validate[Category] mustBe a[JsError]
    }

    "must fail to read a non-number value" in {
      JsString("1").validate[Category] mustBe a[JsError]
    }
  }
}
