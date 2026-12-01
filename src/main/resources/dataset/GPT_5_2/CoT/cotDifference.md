# CoT

**Table values interpretation:**

- Values are compared only with values of the same attribute (Class.attribute). Each
attribute with at least two values gets a diversity score, and the scores are averaged
over the attributes, each with the same weight.
- **1.0** means that the values are completely **different**.
- **0.0** means the values are entirely **identical**.
- **NaN** indicates that no attribute of that type has at least two values.

## addressbook

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | NaN | 0.9858 | 0.6742 |
| edge | NaN | 1.0000 | 0.7873 |
| invalid | NaN | 0.7528 | 0.4835 |
| baseline | NaN | 0.9917 | 0.6458 |
| boundary | NaN | NaN | NaN |
| ALL Categories | NaN | 0.9725 | 0.6986 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | NaN | 0.9601 | 0.6728 |
| edge | NaN | 0.9833 | 0.8222 |
| invalid | NaN | 0.9444 | 0.6441 |
| baseline | NaN | 0.9889 | 0.6727 |
| boundary | NaN | NaN | NaN |
| ALL Categories | NaN | 0.9730 | 0.7133 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | NaN | 0.9708 | 0.6652 |
| edge | NaN | 0.9821 | 0.8452 |
| invalid | NaN | 0.9242 | 0.5857 |
| baseline | NaN | 0.9831 | 0.6607 |
| boundary | NaN | 0.9955 | 0.7704 |
| ALL Categories | NaN | 0.9818 | 0.7131 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | NaN | 0.9846 | 0.6765 |
| edge | NaN | 1.0000 | 0.8828 |
| invalid | NaN | 0.9028 | 0.5337 |
| baseline | NaN | 0.9603 | 0.6404 |
| boundary | NaN | 1.0000 | 0.8281 |
| ALL Categories | NaN | 0.9763 | 0.6979 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | NaN | 0.9684 | 0.6628 |
| edge | NaN | 0.9611 | 0.7419 |
| invalid | NaN | 0.9167 | 0.5652 |
| baseline | NaN | 0.9385 | 0.6193 |
| boundary | NaN | 1.0000 | 0.7472 |
| ALL Categories | NaN | 0.9721 | 0.6936 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | NaN | 0.9728 | 0.6513 |
| edge | NaN | NaN | NaN |
| invalid | NaN | 0.9222 | 0.5824 |
| baseline | NaN | 0.9848 | 0.6535 |
| boundary | NaN | 0.9556 | 0.7330 |
| ALL Categories | NaN | 0.9767 | 0.6819 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | NaN | 0.9785 | 0.7082 |

## bank

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9940 | 0.8171 |
| edge | 1.0000 | 1.0000 | 0.8340 |
| invalid | 1.0000 | 1.0000 | 0.8656 |
| baseline | 1.0000 | 0.8889 | 0.7556 |
| boundary | 0.9667 | 1.0000 | 0.8192 |
| ALL Categories | 0.9717 | 0.9927 | 0.8076 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.7889 |
| edge | 0.8095 | 1.0000 | 0.7965 |
| invalid | 1.0000 | 0.9722 | 0.7983 |
| baseline | 1.0000 | 0.9833 | 0.8304 |
| boundary | 0.9028 | 1.0000 | 0.6511 |
| ALL Categories | 0.9452 | 0.9918 | 0.8054 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9899 | 0.7868 |
| edge | 0.9056 | 1.0000 | 0.8064 |
| invalid | 1.0000 | 1.0000 | 0.7261 |
| baseline | 1.0000 | 1.0000 | 0.7952 |
| boundary | 0.8889 | 1.0000 | 0.6735 |
| ALL Categories | 0.9582 | 0.9915 | 0.7948 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9924 | 0.7860 |
| edge | 0.8762 | 1.0000 | 0.7868 |
| invalid | 1.0000 | 0.9167 | 0.6949 |
| baseline | 1.0000 | 1.0000 | 0.8022 |
| boundary | 0.8333 | 1.0000 | 0.7356 |
| ALL Categories | 0.9665 | 0.9929 | 0.8084 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.7877 |
| edge | 0.7619 | 1.0000 | 0.8399 |
| invalid | 1.0000 | 0.8000 | 0.6336 |
| baseline | 1.0000 | 1.0000 | 0.8200 |
| boundary | 0.9500 | 1.0000 | 0.7786 |
| ALL Categories | 0.9573 | 0.9942 | 0.8171 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9963 | 0.7605 |
| edge | 0.9500 | 1.0000 | 0.7449 |
| invalid | 1.0000 | 1.0000 | 0.8943 |
| baseline | 1.0000 | 0.9762 | 0.7153 |
| boundary | 0.9500 | 0.9954 | 0.7944 |
| ALL Categories | 0.9786 | 0.9966 | 0.8090 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.9582 | 0.9950 | 0.8128 |

## football

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.7439 | 0.9860 | 0.5698 |
| edge | 0.7500 | 0.8333 | 0.5856 |
| invalid | 0.7462 | 0.9896 | 0.5467 |
| baseline | 0.8311 | 0.9259 | 0.5311 |
| boundary | 0.7500 | 0.8750 | 0.5613 |
| ALL Categories | 0.7321 | 0.9815 | 0.5948 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.8615 | 0.9690 | 0.5489 |
| edge | 0.9488 | 0.9499 | 0.5541 |
| invalid | 0.8533 | 0.9200 | 0.4740 |
| baseline | 0.7182 | 0.9781 | 0.6006 |
| boundary | 0.9436 | 0.9397 | 0.5581 |
| ALL Categories | 0.7835 | 0.9853 | 0.6040 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.8271 | 0.9834 | 0.5572 |
| edge | 1.0000 | 0.8725 | 0.5651 |
| invalid | 0.8400 | 0.9866 | 0.5273 |
| baseline | 0.8701 | 0.9842 | 0.5659 |
| boundary | 0.8036 | 0.9377 | 0.5709 |
| ALL Categories | 0.7798 | 0.9853 | 0.6198 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.8728 | 0.9706 | 0.5609 |
| edge | 0.8500 | 0.9604 | 0.5441 |
| invalid | 0.8400 | 0.9167 | 0.4453 |
| baseline | 0.8330 | 0.9290 | 0.5592 |
| boundary | 0.4000 | 0.9073 | 0.5848 |
| ALL Categories | 0.8449 | 0.9857 | 0.6134 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.7921 | 0.9374 | 0.5550 |
| edge | 0.9627 | 0.9503 | 0.5594 |
| invalid | 0.5867 | 0.9750 | 0.5629 |
| baseline | 0.7483 | 0.9762 | 0.5701 |
| boundary | 0.8667 | 0.9863 | 0.5761 |
| ALL Categories | 0.8405 | 0.9908 | 0.6175 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.7024 | 0.9642 | 0.5587 |
| edge | 0.7608 | 0.9028 | 0.5494 |
| invalid | 0.8533 | 0.9750 | 0.5520 |
| baseline | 0.7423 | 0.9665 | 0.5515 |
| boundary | 0.9097 | 0.9685 | 0.5628 |
| ALL Categories | 0.7754 | 0.9911 | 0.6132 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.7795 | 0.9967 | 0.6227 |

## hotelmanagement

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9630 | 0.9167 | 0.4439 |
| edge | 0.8889 | 0.7500 | 0.4128 |
| invalid | 1.0000 | 1.0000 | 0.4118 |
| baseline | 1.0000 | 1.0000 | 0.4658 |
| boundary | 0.6667 | 0.6667 | 0.4333 |
| ALL Categories | 0.8838 | 0.9193 | 0.4833 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9333 | 1.0000 | 0.4650 |
| edge | 1.0000 | 1.0000 | 0.9266 |
| invalid | 0.9000 | 1.0000 | 0.5085 |
| baseline | 1.0000 | 1.0000 | 0.8157 |
| boundary | 0.9818 | 1.0000 | 0.3989 |
| ALL Categories | 0.9468 | 0.9881 | 0.6169 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9630 | 1.0000 | 0.4788 |
| edge | 0.9926 | 1.0000 | 0.6835 |
| invalid | 1.0000 | 0.5000 | 0.3597 |
| baseline | 1.0000 | 1.0000 | 0.4642 |
| boundary | 1.0000 | 1.0000 | 0.4992 |
| ALL Categories | 0.9375 | 0.9879 | 0.6074 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9259 | 0.9167 | 0.4535 |
| edge | 0.9389 | 0.9667 | 0.6359 |
| invalid | 1.0000 | 1.0000 | 0.8519 |
| baseline | 1.0000 | 0.7500 | 0.4777 |
| boundary | 0.9060 | 0.8667 | 0.3892 |
| ALL Categories | 0.9057 | 0.9774 | 0.5953 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9407 | 1.0000 | 0.5273 |
| edge | 0.8333 | 1.0000 | 0.7719 |
| invalid | 0.7778 | 1.0000 | 0.8421 |
| baseline | 1.0000 | 1.0000 | 0.4524 |
| boundary | 0.6667 | 1.0000 | 0.7241 |
| ALL Categories | 0.9119 | 1.0000 | 0.6958 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9200 | 1.0000 | 0.5160 |
| edge | 0.5000 | 1.0000 | 0.8173 |
| invalid | 1.0000 | 1.0000 | 0.7599 |
| baseline | 0.9630 | 0.7500 | 0.4318 |
| boundary | 0.5000 | 1.0000 | 0.6250 |
| ALL Categories | 0.8860 | 0.9911 | 0.6225 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.9140 | 0.9935 | 0.6189 |

## myexpenses

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9948 | 0.6474 |
| edge | 1.0000 | 0.8000 | 0.7160 |
| invalid | 1.0000 | 1.0000 | 0.7433 |
| baseline | 1.0000 | 0.8889 | 0.6093 |
| boundary | NaN | NaN | NaN |
| ALL Categories | 1.0000 | 0.9089 | 0.5815 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9917 | 0.6446 |
| edge | 0.0000 | 0.8286 | 0.4899 |
| invalid | 1.0000 | 1.0000 | 0.5417 |
| baseline | 1.0000 | 0.9600 | 0.7193 |
| boundary | 0.7000 | 0.9200 | 0.7687 |
| ALL Categories | 0.9431 | 0.9526 | 0.6159 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9937 | 0.6416 |
| edge | 0.9861 | 1.0000 | 0.7973 |
| invalid | 0.9167 | 0.5000 | 0.2779 |
| baseline | 1.0000 | 0.9683 | 0.6147 |
| boundary | 0.8000 | 0.9714 | 0.6478 |
| ALL Categories | 0.9919 | 0.9565 | 0.6314 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9958 | 0.5990 |
| edge | 0.9861 | 0.8889 | 0.5961 |
| invalid | 1.0000 | 1.0000 | 0.7171 |
| baseline | 1.0000 | 0.5000 | 0.1000 |
| boundary | NaN | 1.0000 | 0.7824 |
| ALL Categories | 0.9647 | 0.9755 | 0.6192 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9979 | 0.6226 |
| edge | 1.0000 | 1.0000 | 0.6957 |
| invalid | 1.0000 | 1.0000 | 0.6159 |
| baseline | 1.0000 | 0.9905 | 0.5605 |
| boundary | 1.0000 | 0.8571 | 0.6458 |
| ALL Categories | 0.9753 | 0.9907 | 0.6639 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 0.9929 | 0.6044 |
| edge | 0.9667 | 0.9238 | 0.5489 |
| invalid | NaN | 1.0000 | 0.7973 |
| baseline | 1.0000 | 1.0000 | 0.6409 |
| boundary | 0.6000 | 0.5000 | 0.3965 |
| ALL Categories | 0.9867 | 0.9883 | 0.6531 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.9744 | 0.9893 | 0.6447 |

## pickupnet

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.4931 |
| edge | 0.9524 | 1.0000 | 0.5098 |
| invalid | 1.0000 | 0.5238 | 0.3318 |
| baseline | 1.0000 | 1.0000 | 0.4808 |
| boundary | 1.0000 | 1.0000 | 0.6567 |
| ALL Categories | 0.9975 | 0.9937 | 0.6628 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.5532 |
| edge | 0.8000 | 1.0000 | 0.5415 |
| invalid | 0.9333 | 0.9524 | 0.5054 |
| baseline | 1.0000 | 1.0000 | 0.4871 |
| boundary | 1.0000 | 1.0000 | 0.5360 |
| ALL Categories | 0.9849 | 0.9993 | 0.7042 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.5543 |
| edge | 0.9821 | 1.0000 | 0.5095 |
| invalid | 1.0000 | 1.0000 | 0.5727 |
| baseline | 1.0000 | 1.0000 | 0.5633 |
| boundary | 1.0000 | 1.0000 | 0.4885 |
| ALL Categories | 0.9994 | 1.0000 | 0.6933 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.4986 |
| edge | 1.0000 | 0.9524 | 0.5005 |
| invalid | 1.0000 | 0.9167 | 0.4315 |
| baseline | 1.0000 | 1.0000 | 0.4978 |
| boundary | NaN | NaN | NaN |
| ALL Categories | 1.0000 | 0.9973 | 0.6760 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.5228 |
| edge | 0.9924 | 1.0000 | 0.5335 |
| invalid | 1.0000 | 1.0000 | 0.5603 |
| baseline | 1.0000 | 1.0000 | 0.5154 |
| boundary | 1.0000 | 1.0000 | 0.5503 |
| ALL Categories | 0.9981 | 1.0000 | 0.6953 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 1.0000 | 1.0000 | 0.5561 |
| edge | 1.0000 | 1.0000 | 0.5191 |
| invalid | 1.0000 | 1.0000 | 0.5385 |
| baseline | 1.0000 | 1.0000 | 0.5830 |
| boundary | 1.0000 | 1.0000 | 0.6064 |
| ALL Categories | 1.0000 | 0.9998 | 0.6914 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.9983 | 0.9996 | 0.7042 |

## restaurant

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9777 | 0.9864 | 0.6407 |
| edge | 0.8571 | 0.9697 | 0.5718 |
| invalid | 1.0000 | 0.9091 | 0.6110 |
| baseline | 0.9792 | 1.0000 | 0.6204 |
| boundary | 0.9167 | 0.8750 | 0.5457 |
| ALL Categories | 0.9049 | 0.9862 | 0.6657 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9402 | 0.9907 | 0.6357 |
| edge | 0.9167 | 0.9739 | 0.6581 |
| invalid | 0.9905 | 1.0000 | 0.6015 |
| baseline | 0.9226 | 1.0000 | 0.6024 |
| boundary | 0.9093 | 0.9167 | 0.5666 |
| ALL Categories | 0.9276 | 0.9911 | 0.6663 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9431 | 0.9860 | 0.5983 |
| edge | 0.9208 | 0.9082 | 0.5827 |
| invalid | 1.0000 | 0.9000 | 0.5486 |
| baseline | 1.0000 | 1.0000 | 0.5971 |
| boundary | 0.8333 | 1.0000 | 0.6245 |
| ALL Categories | 0.9399 | 0.9905 | 0.6723 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9271 | 0.9849 | 0.6288 |
| edge | 0.9375 | 0.9191 | 0.6710 |
| invalid | 1.0000 | 0.9000 | 0.5553 |
| baseline | 0.8583 | 0.9853 | 0.6293 |
| boundary | 0.8045 | 0.8089 | 0.4885 |
| ALL Categories | 0.9406 | 0.9924 | 0.6822 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9097 | 0.9902 | 0.6228 |
| edge | 0.7543 | 0.8691 | 0.5768 |
| invalid | 0.8750 | 0.9029 | 0.5659 |
| baseline | 0.8497 | 0.9973 | 0.6136 |
| boundary | 0.8667 | 0.9066 | 0.5347 |
| ALL Categories | 0.8999 | 0.9861 | 0.6781 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9361 | 0.9888 | 0.6599 |
| edge | 0.8952 | 0.9694 | 0.6106 |
| invalid | 0.8750 | 0.8984 | 0.5988 |
| baseline | 0.9458 | 0.9977 | 0.5655 |
| boundary | 0.7250 | 0.9029 | 0.5482 |
| ALL Categories | 0.9408 | 0.9926 | 0.6779 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.9487 | 0.9957 | 0.6863 |

## statemachine

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.7810 | 1.0000 | 0.8128 |
| edge | 1.0000 | 1.0000 | 0.8210 |
| invalid | 0.9333 | 1.0000 | 0.7999 |
| baseline | 1.0000 | 1.0000 | 0.8265 |
| boundary | NaN | 1.0000 | 0.8855 |
| ALL Categories | 0.8492 | 0.9992 | 0.8497 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9231 | 1.0000 | 0.8261 |
| edge | NaN | 1.0000 | 0.9434 |
| invalid | 0.9333 | 1.0000 | 0.7656 |
| baseline | 0.9556 | 1.0000 | 0.8021 |
| boundary | NaN | 1.0000 | 0.8125 |
| ALL Categories | 0.9261 | 1.0000 | 0.8480 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9869 | 1.0000 | 0.8433 |
| edge | 1.0000 | 1.0000 | 0.9157 |
| invalid | 0.7000 | 1.0000 | 0.8495 |
| baseline | 1.0000 | 1.0000 | 0.8079 |
| boundary | 1.0000 | 1.0000 | 0.8057 |
| ALL Categories | 0.9752 | 1.0000 | 0.8598 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9053 | 1.0000 | 0.8558 |
| edge | 1.0000 | 1.0000 | 0.7640 |
| invalid | 1.0000 | 1.0000 | 0.7629 |
| baseline | 0.9778 | 1.0000 | 0.8553 |
| boundary | 0.0000 | 1.0000 | 0.7735 |
| ALL Categories | 0.9073 | 1.0000 | 0.8627 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9415 | 1.0000 | 0.8332 |
| edge | NaN | 1.0000 | 0.9423 |
| invalid | 0.9333 | 1.0000 | 0.8080 |
| baseline | 1.0000 | 1.0000 | 0.8462 |
| boundary | 1.0000 | 1.0000 | 0.8236 |
| ALL Categories | 0.9402 | 1.0000 | 0.8555 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.8233 | 1.0000 | 0.8082 |
| edge | 0.9643 | 1.0000 | 0.9257 |
| invalid | 0.9048 | 1.0000 | 0.7562 |
| baseline | 1.0000 | 1.0000 | 0.8513 |
| boundary | NaN | 1.0000 | 0.8513 |
| ALL Categories | 0.9173 | 0.9998 | 0.8716 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.9281 | 0.9999 | 0.8650 |

## vehiclerental

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9921 | 0.9933 | 0.5241 |
| edge | 0.3333 | 0.8000 | 0.5591 |
| invalid | 1.0000 | 1.0000 | 0.6471 |
| baseline | 1.0000 | 1.0000 | 0.4787 |
| boundary | 1.0000 | 1.0000 | 0.8267 |
| ALL Categories | 0.9357 | 0.9762 | 0.5457 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9815 | 0.9929 | 0.5181 |
| edge | 1.0000 | 0.8750 | 0.6240 |
| invalid | 1.0000 | 1.0000 | 0.6216 |
| baseline | 1.0000 | 1.0000 | 0.5844 |
| boundary | 1.0000 | 1.0000 | 0.6369 |
| ALL Categories | 0.9601 | 0.9902 | 0.5674 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9704 | 0.9857 | 0.5315 |
| edge | 0.8818 | 0.9000 | 0.6865 |
| invalid | 1.0000 | 1.0000 | 0.5769 |
| baseline | 1.0000 | 1.0000 | 0.5225 |
| boundary | 1.0000 | 1.0000 | 0.6399 |
| ALL Categories | 0.9553 | 0.9937 | 0.6218 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9621 | 0.9956 | 0.5426 |
| edge | 1.0000 | 0.9852 | 0.7644 |
| invalid | 1.0000 | 1.0000 | 0.6179 |
| baseline | 1.0000 | 1.0000 | 0.5159 |
| boundary | 0.6667 | 1.0000 | 0.5184 |
| ALL Categories | 0.9504 | 0.9939 | 0.5920 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9874 | 0.9861 | 0.5278 |
| edge | 0.8182 | 0.8900 | 0.5672 |
| invalid | 1.0000 | 1.0000 | 0.5801 |
| baseline | 1.0000 | 1.0000 | 0.5098 |
| boundary | 0.9394 | 1.0000 | 0.6017 |
| ALL Categories | 0.9676 | 0.9927 | 0.5524 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9600 | 0.9881 | 0.4353 |
| edge | 1.0000 | 1.0000 | 0.7369 |
| invalid | 1.0000 | 1.0000 | 0.6642 |
| baseline | 1.0000 | 1.0000 | 0.5839 |
| boundary | 0.9444 | 1.0000 | 0.5131 |
| ALL Categories | 0.9520 | 0.9959 | 0.5709 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.9518 | 0.9934 | 0.5783 |

## videoclub

| gen1 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9778 | 1.0000 | 0.6145 |
| edge | 0.9444 | 1.0000 | 0.8080 |
| invalid | 1.0000 | 1.0000 | 0.7057 |
| baseline | 1.0000 | 1.0000 | 0.6289 |
| boundary | 0.5000 | 1.0000 | 0.6852 |
| ALL Categories | 0.8601 | 0.9916 | 0.6954 |

| gen2 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9537 | 1.0000 | 0.6839 |
| edge | 0.6667 | 0.8000 | 0.7373 |
| invalid | 1.0000 | 1.0000 | 0.6647 |
| baseline | 0.9444 | 0.9444 | 0.6042 |
| boundary | 1.0000 | 1.0000 | 0.7817 |
| ALL Categories | 0.9353 | 0.9874 | 0.7511 |

| gen3 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9481 | 1.0000 | 0.5982 |
| edge | 0.8990 | 0.9949 | 0.9076 |
| invalid | 1.0000 | 1.0000 | 0.6524 |
| baseline | 0.9667 | 0.9667 | 0.6286 |
| boundary | 0.5000 | 1.0000 | 0.6102 |
| ALL Categories | 0.8967 | 0.9981 | 0.6736 |

| gen4 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9537 | 0.9444 | 0.5811 |
| edge | 0.8333 | 0.9778 | 0.8086 |
| invalid | 1.0000 | 0.8889 | 0.5568 |
| baseline | 0.9667 | 0.9667 | 0.6361 |
| boundary | 0.0000 | 1.0000 | 0.8928 |
| ALL Categories | 0.8244 | 0.9924 | 0.7353 |

| gen5 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9394 | 0.9545 | 0.6188 |
| edge | 0.7619 | 1.0000 | 0.8980 |
| invalid | 1.0000 | 1.0000 | 0.5915 |
| baseline | 0.9778 | 0.9333 | 0.5878 |
| boundary | NaN | NaN | NaN |
| ALL Categories | 0.8823 | 0.9908 | 0.7686 |

| gen6 | Numeric | StringEquals | StringLv |
|---|---|---|---|
| complex | 0.9643 | 0.9881 | 0.6518 |
| edge | 0.8667 | 1.0000 | 0.9185 |
| invalid | 1.0000 | 1.0000 | 0.5977 |
| baseline | 0.9683 | 0.9683 | 0.6398 |
| boundary | 0.5000 | 1.0000 | 0.8995 |
| ALL Categories | 0.9021 | 0.9975 | 0.7570 |

| ALL Generations | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Generations | 0.8886 | 0.9980 | 0.7396 |

## ALL Experiments

| ALL Experiments | Numeric | StringEquals | StringLv |
|---|---|---|---|
| ALL Systems | 0.9134 | 0.9931 | 0.6660 |